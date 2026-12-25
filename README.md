# Spring Boot: OpenAPI (Swagger) y Actuator — API de productos

Proyecto de práctica que da el siguiente paso tras la caché y las tareas programadas: que una API se pueda **explorar** (documentación OpenAPI generada desde el código) y **observar** (endpoints de Actuator) sin herramientas externas.

## Qué practico

- **springdoc-openapi**: `@Tag`, `@Operation` y `@ApiResponse` en el controlador generan `/v3/api-docs` y la Swagger UI en `/swagger-ui.html`; el título y la descripción salen de un bean `OpenAPI`.
- **Spring Boot Actuator**: expongo solo `health`, `info` y `metrics` (`management.endpoints.web.exposure.include`), con detalle de salud activado para practicar. En un entorno real no se expondría todo sin seguridad.
- CRUD mínimo en memoria con validación (`@Valid`, `@NotBlank`, `@Positive`) y tests MockMvc que comprueban también que OpenAPI y Actuator responden.

## Tecnologías

Java 21, Spring Boot 3.3, springdoc-openapi 2.6, Actuator, Maven, JUnit 5 + MockMvc.

## Cómo ejecutarlo

```bash
mvn test
mvn spring-boot:run
```

- Swagger UI: http://localhost:8080/swagger-ui.html
- Productos: `GET http://localhost:8080/api/productos`
- Salud: `GET http://localhost:8080/actuator/health`
- Info: `GET http://localhost:8080/actuator/info`
