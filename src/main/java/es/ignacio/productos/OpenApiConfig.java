package es.ignacio.productos;
import io.swagger.v3.oas.models.OpenAPI; import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
@Configuration public class OpenApiConfig {
    @Bean OpenAPI apiProductos() {
        return new OpenAPI().info(new Info().title("API de productos")
            .description("Práctica de Spring Boot: OpenAPI/Swagger UI y Actuator")
            .version("1.0"));
    }
}
