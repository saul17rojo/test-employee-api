# Employee REST API

API REST para la gestión de empleados, desarrollada con Java 17 y Spring Boot 4.2.0, utilizando MySQL como base de datos.

## Tecnologías utilizadas

- Java 17
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- MySQL 8.0
- Maven
- Docker y Docker Compose
- Swagger / OpenAPI
- Spring Boot Actuator
- JUnit 5 y Mockito

## Requisitos

Para ejecutar el proyecto mediante Docker se necesita:

- Docker Desktop.
- Git.

No es necesario instalar Java, Maven ni MySQL localmente.

## Configuración

1. Clonar el repositorio:

```bash
git clone https://github.com/saul17rojo/test-employee-api.git
cd test-employee-api
```

2. Crear el archivo `.env` a partir del ejemplo:

```powershell
Copy-Item .env.example .env
```

3. Configurar las credenciales en `.env`:

```properties
DB_USERNAME=root
DB_PASSWORD=PASSWORD
```

Sustituir `PASSWORD` por una contraseña propia.

## Ejecución con Docker

Construir y levantar los contenedores:

```bash
docker compose up --build -d
```

Verificar los contenedores:

```bash
docker compose ps
```

Consultar los logs:

```bash
docker compose logs -f employee-api
```

## Acceso a la aplicación

| Recurso | URL |
|---|---|
| Swagger UI | http://localhost:8080/swagger-ui/index.html |
| OpenAPI JSON | http://localhost:8080/v3/api-docs |
| Health Check | http://localhost:8080/actuator/health |
| API REST | http://localhost:8080/api/employees |

# Postman
Employee API-TEST.postman_collection.json


## Base de datos

- Motor: MySQL 8.0.
- Base de datos: `employee_db`.
- Puerto interno: `3306`.
- Puerto de acceso desde el equipo: `3307`.
- Persistencia mediante volumen Docker `mysql_data`.

## Funcionalidades

- Registro de empleados.
- Consulta de empleados.
- Consulta por identificador.
- Actualización completa mediante PUT.
- Actualización parcial mediante PATCH.
- Eliminación de empleados.
- Registro múltiple de empleados.
- Búsqueda por nombre.
- Paginación y ordenamiento.
- Validación de datos.
- Manejo global de excepciones.
- Documentación Swagger/OpenAPI.
- Health Check con Actuator.

## Detener la aplicación

```bash
docker compose down
```

Los datos de MySQL permanecen almacenados en el volumen Docker.

Para eliminar también los datos persistidos:

```bash
docker compose down -v
```

**Advertencia:** el segundo comando elimina permanentemente el volumen de la base de datos.

## Pruebas

Ejecutar las pruebas:

```bash
./mvnw clean test
```

En Windows PowerShell:

```powershell
.\mvnw.cmd clean test
```


## Registro de peticiones y respuestas HTTP (Request y Response)

La aplicación implementa un mecanismo centralizado de registro
de peticiones y respuestas HTTP mediante `OncePerRequestFilter`
de Spring Framework.

Esta implementación permite mejorar la trazabilidad, el monitoreo
y el diagnóstico de errores de las operaciones de la API REST.

### Información de la petición (Request)

- Método HTTP (HTTP Method).
- URI del recurso solicitado (Request URI).
- Tipo de contenido (Content-Type).
- Información del cliente (User-Agent).
- Identificador de correlación (X-Correlation-ID).

### Información de la respuesta (Response)

- Código de estado HTTP (HTTP Status).
- Tipo de contenido de la respuesta (Response Content-Type).
- Tiempo de ejecución en milisegundos (Execution Time).
- Identificador de correlación (X-Correlation-ID).

### Consideraciones de seguridad

- Se excluyen encabezados sensibles como Authorization y Cookie.
- Los encabezados ausentes se registran con el valor N/A.
- Se sanitizan los caracteres de control para prevenir la
  manipulación de los registros (Log Injection).
- Los valores de los encabezados registrados se limitan
  a un máximo de 256 caracteres.
- No se registran los cuerpos de las peticiones y respuestas
  para proteger los datos personales de los empleados.

### Registro HTTP

```text
========== HTTP REQUEST ==========
HTTP Method: GET
Request URI: /api/employees
Content-Type: application/json
User-Agent: Employee-Postman-Test
X-Correlation-ID: EMP-001

========== HTTP RESPONSE =========
Request URI: /api/employees
X-Correlation-ID: EMP-001
HTTP Status: 200
Response Content-Type: application/json
Execution Time: 492 ms
==================================
```

### Consultar los logs de la aplicación

Para visualizar losg en tiempo real
```bash
docker logs -f employee-api
```

Registros del filtro HTTP
desde PowerShell:

```powershell
docker logs --tail 300 employee-api 2>&1 | Select-String "RequestLoggingFilter"
```

## Autor

Proyecto desarrollo Empleados test. Saul Ramirez Rojo
!Gracias de antemano!

