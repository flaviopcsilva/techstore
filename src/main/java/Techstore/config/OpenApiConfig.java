
package Techstore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

/**
 * Configuração geral da documentação OpenAPI / Swagger.
 *
 * Define as informações da API e os servidores
 * disponíveis para executar as requisições.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI configurarDocumentacao() {

        return new OpenAPI()

            // Endereços disponíveis para testar a API
            .servers(List.of(

                new Server()
                    .url("http://localhost:8080")
                    .description("Ambiente local"),

                new Server()
                    .url("https://techstore-glt1.onrender.com")
                    .description("Ambiente de produção - Render")

            ))

            // Informações gerais da documentação
            .info(new Info()
                .title("Techstore API")
                .description(
                    "API REST para gerenciamento de produtos de uma loja virtual. " +
                    "Desenvolvida com Java 21, Spring Boot, Spring Data JPA " +
                    "e PostgreSQL."
                )
                .version("1.0.0")

                .contact(new Contact()
                    .name("Equipe Techstore")
                    .url("https://github.com/flaviopcsilva/")
                )

                .license(new License()
                    .name("Uso educacional")
                )
            );
    }
}
