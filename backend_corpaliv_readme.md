# Backend Corpaliv (Microservicios Spring Boot)

Backend compuesto por tres microservicios independientes construidos con Spring Boot, Spring Data JPA y base de datos en memoria H2.

## Microservicios

* **`ms-contenidos` (Puerto `9091`)**

  * Base H2: `contenidosdb`

  * Ruta base: `/api/contenidos` (`GET`, `POST`, etc. según controlador)

* **`ms-vinculacion` (Puerto `9092`)**

  * Base H2: `vinculaciondb`

  * Ruta base: `/api/solicitudes` (`GET`, `POST`, `PUT /{id}/estado`, `DELETE /{id}`)

* **`ms-donaciones` (Puerto `9093`)**

  * Base H2: `donacionesdb`

  * Ruta base: `/api/donaciones` (`GET`, `GET /total-recaudado`, `POST`, `PUT /{id}/confirmar`, `DELETE /{id}`)

## Cómo ejecutar

Desde la carpeta de cada microservicio (en Windows usa `.\mvnw.cmd` y en Linux/macOS `./mvnw`):

```
.\mvnw.cmd spring-boot:run

```

## Pruebas unitarias

Cada microservicio incluye pruebas unitarias con JUnit 5 y Mockito (`*ApplicationTests.java`). Para ejecutarlas en cada carpeta:

```
.\mvnw.cmd test

```