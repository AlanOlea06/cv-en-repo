# CV API — Aplicaciones Web Orientadas a Servicios (U3 > E2)

API RESTful hecha con **Spring Boot** que expone los datos del CV de Alan (datos
personales, experiencia laboral, formación académica y habilidades) con las
4 operaciones CRUD, en formato **JSON** estricto.

## Requisitos previos

- **JDK 17** o superior
- **Maven 3.8+** (o usa el wrapper `mvnw` si lo agregas con `mvn -N wrapper:wrapper`)
- Java IDE recomendado: IntelliJ IDEA / Spring Tool Suite / VS Code con extensión Java

## Cómo ejecutar

```bash
cd cv-api
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

> **Nota:** no pude compilar/probar este proyecto en el entorno donde lo generé porque
> no tiene salida a Maven Central (solo a un set limitado de dominios). El código
> sigue exactamente las convenciones estándar de Spring Boot 3 / Jakarta, pero te
> recomiendo correr `mvn clean install` en tu máquina antes de grabar el video, por si
> hay que ajustar algún detalle mínimo.

Al arrancar por primera vez, la app copia los datos semilla
(`src/main/resources/cv-data-seed.json`, ya con tu información real) hacia
`data/cv-data.json`, que es el archivo que se lee/escribe en cada petición.
Así los cambios (POST/PUT/DELETE) persisten entre reinicios, igual que en
VoluntApp y ChamApp.

## Estructura del proyecto

```
cv-api/
├── pom.xml
├── src/main/java/com/utch/cvapi/
│   ├── CvApiApplication.java        # Clase principal
│   ├── controller/CvController.java # Endpoints REST
│   ├── service/CvService.java       # Lógica de negocio + generación de IDs
│   ├── repository/CvDataStore.java  # Persistencia en archivo JSON
│   ├── model/                       # DatosPersonales, ExperienciaLaboral,
│   │                                 # FormacionAcademica, Habilidad, CurriculumVitae
│   └── exception/                   # Manejo global de errores (404 / 400 / 500)
├── src/main/resources/
│   ├── application.properties
│   └── cv-data-seed.json            # Datos iniciales de tu CV
└── postman/CV-API.postman_collection.json
```

## Endpoints

Todas las peticiones y respuestas son JSON (`Content-Type: application/json`).

| Recurso | Método | URL | Descripción | Código éxito |
|---|---|---|---|---|
| CV completo | GET | `/api/cv` | Devuelve el CV entero | 200 |
| Datos personales | GET | `/api/cv/datos-personales` | Obtiene datos personales | 200 |
| Datos personales | PUT | `/api/cv/datos-personales` | Actualiza datos personales | 200 |
| Experiencia | GET | `/api/cv/experiencia` | Lista toda la experiencia | 200 |
| Experiencia | GET | `/api/cv/experiencia/{id}` | Obtiene una experiencia | 200 / 404 |
| Experiencia | POST | `/api/cv/experiencia` | Crea una experiencia | 201 |
| Experiencia | PUT | `/api/cv/experiencia/{id}` | Actualiza una experiencia | 200 / 404 |
| Experiencia | DELETE | `/api/cv/experiencia/{id}` | Elimina una experiencia | 204 / 404 |
| Educación | GET | `/api/cv/educacion` | Lista toda la formación | 200 |
| Educación | GET | `/api/cv/educacion/{id}` | Obtiene una formación | 200 / 404 |
| Educación | POST | `/api/cv/educacion` | Crea una formación | 201 |
| Educación | PUT | `/api/cv/educacion/{id}` | Actualiza una formación | 200 / 404 |
| Educación | DELETE | `/api/cv/educacion/{id}` | Elimina una formación | 204 / 404 |
| Habilidades | GET | `/api/cv/habilidades` | Lista todas las habilidades | 200 |
| Habilidades | GET | `/api/cv/habilidades/{id}` | Obtiene una habilidad | 200 / 404 |
| Habilidades | POST | `/api/cv/habilidades` | Crea una habilidad | 201 |
| Habilidades | PUT | `/api/cv/habilidades/{id}` | Actualiza una habilidad | 200 / 404 |
| Habilidades | DELETE | `/api/cv/habilidades/{id}` | Elimina una habilidad | 204 / 404 |

Errores devuelven JSON con `status`, `error`, `message`, `timestamp` (y `detalles`
si es un error de validación de campos obligatorios), por ejemplo un 404:

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Experiencia laboral con id 99 no encontrada",
  "timestamp": "2026-07-14T12:00:00"
}
```

## Ejemplos con curl

```bash
# Leer el CV completo
curl http://localhost:8080/api/cv

# Crear una nueva habilidad
curl -X POST http://localhost:8080/api/cv/habilidades \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Docker","categoria":"DevOps","nivel":"Basico"}'

# Actualizar una experiencia (id 2)
curl -X PUT http://localhost:8080/api/cv/experiencia/2 \
  -H "Content-Type: application/json" \
  -d '{"puesto":"Desarrollador Senior","organizacion":"Finbalance","descripcion":"...","tecnologias":["React Native"],"fechaInicio":"2026-02","fechaFin":"Presente"}'

# Eliminar una formación académica (id 1)
curl -X DELETE http://localhost:8080/api/cv/educacion/1
```

También puedes importar `postman/CV-API.postman_collection.json` en Postman
para probar cada endpoint con un clic — útil para grabar el video de evidencia.

## Cómo esto cubre la rúbrica

- **Funcionalidad CRUD:** las 4 operaciones (Create/Read/Update/Delete) están
  implementadas para experiencia, educación y habilidades; datos personales
  tiene Read/Update (es un recurso único, no una lista).
- **Diseño de arquitectura REST:** métodos HTTP correctos (GET/POST/PUT/DELETE),
  códigos de estado semánticos (200, 201, 204, 404, 400, 500) y URLs con
  sustantivos en plural (`/experiencia`, `/educacion`, `/habilidades`).
- **Manejo de datos y JSON:** `@Valid` + `jakarta.validation` en los modelos
  evita campos vacíos en los campos obligatorios; la respuesta de error de
  validación (400) lista qué campo falló.
- **Calidad de código:** capas separadas (`controller` → `service` →
  `repository`), manejo global de excepciones, sin lógica duplicada.

## Para el video de evidencia

Muestra en orden: GET del CV completo, luego GET/POST/PUT/DELETE de al menos
una de las tres colecciones (experiencia, educación o habilidades), y un caso
de error (por ejemplo GET a un id que no existe, para ver el 404). Después
enseña brevemente el código: `CvController`, `CvService`, y el archivo
`data/cv-data.json` cambiando en tiempo real conforme haces las peticiones.
