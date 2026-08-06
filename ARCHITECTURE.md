# Arquitectura de CV API — cómo funciona por dentro

Este documento explica, capa por capa, qué hace cada archivo y cómo viaja una
petición desde que llega hasta que se guarda. Es un complemento del `README.md`
(que se enfoca en cómo correr el proyecto y qué endpoints existen).

## El patrón: Controller → Service → Repository

El proyecto sigue el patrón de capas más común en Spring Boot. Cada capa tiene
una única responsabilidad, y solo habla con la capa inmediatamente inferior:

```
Cliente (Postman/curl)
        │  petición HTTP en JSON
        ▼
CvController        → traduce HTTP a llamadas a Java, valida el body, arma la respuesta
        │
        ▼
CvService            → lógica de negocio: genera IDs, aplica reglas
        │
        ▼
CvDataStore           → lee/escribe el archivo JSON en disco
        │
        ▼
data/cv-data.json     → persistencia real
```

Esta separación es justo lo que pide el criterio "Calidad del Código" de la
rúbrica: nada de lógica de negocio mezclada dentro del controller, ni acceso a
archivos disperso por todos lados.

## Capa 1 — `CvController` (el punto de entrada)

Cada método está anotado con `@GetMapping`, `@PostMapping`, `@PutMapping` o
`@DeleteMapping`, que le dicen a Spring qué URL y qué verbo HTTP debe atender.

```java
@PostMapping("/experiencia")
public ResponseEntity<ExperienciaLaboral> crearExperiencia(@Valid @RequestBody ExperienciaLaboral nueva) {
    ExperienciaLaboral creada = cvService.crearExperiencia(nueva);
    URI ubicacion = URI.create("/api/cv/experiencia/" + creada.getId());
    return ResponseEntity.created(ubicacion).body(creada);
}
```

- `@RequestBody` le dice a Spring "convierte el JSON que llegó en un objeto
  `ExperienciaLaboral`". Esto lo hace Jackson automáticamente (ya viene
  incluido en `spring-boot-starter-web`).
- `@Valid` activa las validaciones que pusimos en el modelo (`@NotBlank`).
  Si `puesto` u `organizacion` vienen vacíos, la petición ni siquiera llega
  al cuerpo del método — Spring la rechaza antes, con un 400.
- El controller **no sabe nada de cómo se guardan los datos**. Solo llama a
  `cvService.crearExperiencia(...)` y confía en que le regrese un objeto
  listo. Esa es la idea de "separación de responsabilidades".
- `ResponseEntity.created(ubicacion)` genera automáticamente un `201 Created`
  con el header `Location`, que es la forma "correcta" en REST de decir
  "aquí está tu nuevo recurso".

## Capa 2 — `CvService` (la lógica de negocio)

```java
public ExperienciaLaboral crearExperiencia(ExperienciaLaboral nueva) {
    List<ExperienciaLaboral> lista = obtenerExperiencias();
    int nuevoId = lista.stream().mapToInt(ExperienciaLaboral::getId).max().orElse(0) + 1;
    nueva.setId(nuevoId);
    lista.add(nueva);
    dataStore.guardarDatos();
    return nueva;
}
```

Aquí pasan tres cosas:
1. Calcula el siguiente ID disponible (el máximo de los IDs actuales + 1;
   si la lista está vacía, empieza en 1).
2. Modifica la lista **en memoria** (el objeto `CurriculumVitae` que vive
   dentro de `CvDataStore`).
3. Le pide a `CvDataStore` que persista ese cambio en disco.

Los métodos de lectura por ID (`obtenerExperienciaPorId`) usan streams de
Java para buscar el elemento; si no lo encuentran, lanzan
`ResourceNotFoundException` en vez de devolver `null`. Eso evita
`NullPointerException` más adelante y le da al controller un error claro
que convertir en HTTP 404.

## Capa 3 — `CvDataStore` (persistencia sin base de datos)

No hay MySQL ni PostgreSQL aquí: el "motor de base de datos" es un archivo
JSON, igual que en VoluntApp o ChamApp.

```java
public void guardarDatos() {
    lock.lock();
    try {
        objectMapper.writeValue(new File(DATA_FILE), curriculumVitae);
    } finally {
        lock.unlock();
    }
}
```

- `ObjectMapper` (de Jackson) convierte el objeto Java `CurriculumVitae`
  completo — con sus listas anidadas — a JSON con una sola llamada.
- El `ReentrantLock` evita que dos peticiones escriban el archivo al mismo
  tiempo y lo corrompan (poco probable en una app de un solo usuario, pero
  es buena práctica).
- Al arrancar la aplicación, si `data/cv-data.json` no existe todavía,
  se copia desde `src/main/resources/cv-data-seed.json` (ahí está tu
  información real precargada) y se guarda como punto de partida.

## Capa 4 — El archivo `data/cv-data.json`

Es el "disco duro" de la aplicación. Ábrelo con cualquier editor de texto
mientras la app está corriendo: cada vez que hagas un POST/PUT/DELETE desde
Postman, verás el archivo cambiar. Eso es justo lo que conviene mostrar en
el video de evidencia — hace muy visual que los datos sí persisten.

## Manejo de errores — `GlobalExceptionHandler`

En vez de que cada método del controller tenga su propio `try/catch`, hay
una sola clase con `@RestControllerAdvice` que "escucha" cualquier excepción
lanzada en cualquier controller de la app y la convierte en una respuesta
JSON consistente:

| Excepción | Código HTTP | Cuándo ocurre |
|---|---|---|
| `ResourceNotFoundException` | 404 | Pides un `id` que no existe |
| `MethodArgumentNotValidException` | 400 | Un campo obligatorio (`@NotBlank`) viene vacío |
| `Exception` (genérica) | 500 | Cualquier otro error inesperado |

Esto es lo que hace que la API "no se caiga" ante datos inválidos — justo
lo que pide el criterio "Manejo de errores y excepciones" de la rúbrica.

## Recorrido completo de una petición real

**`POST /api/cv/experiencia` con body:**
```json
{ "puesto": "Backend Developer", "organizacion": "Acme", "descripcion": "...", "tecnologias": ["Java"], "fechaInicio": "2026-07", "fechaFin": "Presente" }
```

1. Spring convierte el JSON a un objeto `ExperienciaLaboral` (sin `id` todavía).
2. `@Valid` revisa que `puesto` y `organizacion` no estén vacíos. ✅ pasan.
3. `CvController.crearExperiencia()` llama a `cvService.crearExperiencia(nueva)`.
4. `CvService` calcula `id = 5` (porque ya había 4), lo asigna, agrega el
   objeto a la lista en memoria, y llama a `dataStore.guardarDatos()`.
5. `CvDataStore` escribe el `CurriculumVitae` completo (con la nueva
   experiencia incluida) a `data/cv-data.json`.
6. El controller responde `201 Created`, header `Location: /api/cv/experiencia/5`,
   y el JSON del objeto recién creado (ya con su `id`).

**Si en vez de eso pides `GET /api/cv/experiencia/99`:**

1. `CvController.obtenerExperiencia(99)` llama a `cvService.obtenerExperienciaPorId(99)`.
2. El stream de `CvService` no encuentra ningún elemento con `id == 99`.
3. Se lanza `ResourceNotFoundException("Experiencia laboral con id 99 no encontrada")`.
4. `GlobalExceptionHandler` la atrapa y responde `404 Not Found` con un JSON
   como:
```json
{ "status": 404, "error": "Not Found", "message": "Experiencia laboral con id 99 no encontrada", "timestamp": "2026-07-14T12:00:00" }
```

## Por qué está hecho así (y no de otra forma)

- **¿Por qué un archivo JSON y no una base de datos real?** La actividad pide
  "manejo de peticiones y respuestas estrictamente en formato JSON" — no pide
  una base de datos, y este enfoque es más simple de explicar y depurar en
  un video corto. Es el mismo patrón que ya usaste en VoluntApp y ChamApp.
- **¿Por qué separar Controller/Service/Repository si es "solo un CRUD"?**
  Porque es justamente lo que evalúa el criterio de "Calidad del código" —
  además, si más adelante quieres migrar a una base de datos real (por
  ejemplo con Spring Data JPA), solo tendrías que reescribir `CvDataStore`;
  el Controller y el Service no cambiarían casi nada.
