# CV API — Aplicaciones Web Orientadas a Servicios (U4 > E1)

API RESTful hecha con **Spring Boot** que expone los datos del CV de Alan (datos
personales, experiencia laboral, formación académica y habilidades) con las
4 operaciones CRUD, en formato **JSON** estricto. Desplegada en **Railway**
con persistencia en **PostgreSQL (Supabase)**.

## API desplegada

🌐 **URL pública:** `https://cv-en-repo-production.up.railway.app`

Prueba rápida:
```bash
curl https://cv-en-repo-production.up.railway.app/api/cv
```

## Requisitos previos (para correr en local)

- **JDK 17** o superior
- **Maven 3.8+** (el proyecto incluye el wrapper `mvnw`)
- Una base de datos PostgreSQL (recomendado: proyecto gratuito en [Supabase](https://supabase.com))

## Variables de entorno

La app lee la configuración de base de datos desde variables de entorno, no hay
credenciales quemadas en el código:

| Variable | Descripción | Ejemplo |
|---|---|---|
| `DATABASE_URL` | Cadena de conexión JDBC a Postgres | `jdbc:postgresql://host:6543/postgres?sslmode=require` |
| `DB_USER` | Usuario de la base de datos | `postgres.xxxxxxxxxxxx` |
| `DB_PASSWORD` | Contraseña de la base de datos | *(la tuya)* |

En Supabase, estos valores se obtienen desde el botón **Connect** del proyecto,
pestaña **Transaction pooler** (puerto `6543`).

## Cómo ejecutar en local

```bash
cd cv-api
export DATABASE_URL="jdbc:postgresql://tu-host.pooler.supabase.com:6543/postgres?sslmode=require"
export DB_USER="tu-usuario"
export DB_PASSWORD="tu-password"
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

## Base de datos

Las tablas se crean manualmente en el **SQL Editor** de Supabase (no se usa
`ddl-auto` de Hibernate en producción). El script de creación de tablas y carga
de datos iniciales está en `migracion_supabase.sql`, en la raíz del proyecto.

Tablas: `datos_personales`, `experiencia_laboral`, `formacion_academica`, `habilidades`.

## Despliegue

El proyecto se despliega en **Railway** vía Dockerfile (Railway no tiene runtime
nativo para Java, así que se construye una imagen con Maven + JDK 17):

1. Railway detecta el `Dockerfile` en la raíz y construye la imagen automáticamente
   con cada push a la rama `main`.
2. Las variables `DATABASE_URL`, `DB_USER`, `DB_PASSWORD` se configuran en
   Railway → pestaña **Variables**.
3. Railway asigna el puerto dinámicamente vía la variable `PORT`, que la app
   lee con `server.port=${PORT:8080}`.
4. La URL pública se genera en **Settings → Networking → Generate Domain**.

## Estructura del proyecto

```
cv-api/
├── Dockerfile                        # Imagen de build + runtime para Railway
├── migracion_supabase.sql            # Schema y datos iniciales de Supabase
├── pom.xml
├── src/main/java/com/utch/cvapi/
│   ├── CvApiApplication.java         # Clase principal
│   ├── controller/CvController.java  # Endpoints REST
│   ├── service/CvService.java        # Lógica de negocio
│   ├── repository/                   # Interfaces JpaRepository (una por entidad)
│   ├── model/                        # Entidades JPA: DatosPersonales, ExperienciaLaboral,
│   │                                  # FormacionAcademica, Habilidad, CurriculumVitae
│   └── exception/                    # Manejo global de errores (404 / 400 / 500)
├── src/main/resources/
│   └── application.properties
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

## Ejemplos con curl (contra la API en producción)

```bash
# Leer el CV completo
curl https://cv-en-repo-production.up.railway.app/api/cv

# Crear una nueva habilidad
curl -X POST https://cv-en-repo-production.up.railway.app/api/cv/habilidades \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Docker","categoria":"DevOps","nivel":"Intermedio"}'

# Actualizar una experiencia (id 1)
curl -X PUT https://cv-en-repo-production.up.railway.app/api/cv/experiencia/1 \
  -H "Content-Type: application/json" \
  -d '{"puesto":"Full-Stack Developer","organizacion":"Undefined_Club","descripcion":"...","tecnologias":["React","Node.js"],"fechaInicio":"2026-01","fechaFin":"Presente"}'

# Eliminar una experiencia (id 8)
curl -X DELETE https://cv-en-repo-production.up.railway.app/api/cv/experiencia/8
```