package io.sedmugen.expensetracker.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI 3.0 configuration bean specifying metadata, title, version,
 * contact details, and license information for Swagger UI documentation.
 */
@Configuration
public class OpenApiConfig {

    /**
     * Constructs custom OpenAPI specification metadata.
     *
     * @return configured OpenAPI object
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Expense Tracker REST API")
                        .version("1.0.0")
                        .description("Production-grade RESTful API service for personal and group expense management")
                        .contact(new Contact()
                                .name("Saad Mughal")
                                .url("https://github.com/sedmugen"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}

