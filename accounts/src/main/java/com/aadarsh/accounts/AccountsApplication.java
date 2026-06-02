package com.aadarsh.accounts;

import com.aadarsh.accounts.dto.AccountsContactInfoDto;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@OpenAPIDefinition(
        info = @Info(
                title = "Accounts Microservice REST API Documentation",
                description = "LaxmiCheatFund Account Microservice",
                version="V1",
                contact = @Contact(
                        name = "LaxmiCheatFund",
                        email="ashuoofficial@gmail.com",
                        url = "https://www.linkedin.com/in/aadarsh-singh-895b27238/"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.linkedin.com/in/aadarsh-singh-895b27238/"
                )

        ),
        externalDocs = @ExternalDocumentation(
                description = "LaxiCheatFund Bank Account Microservices API Documentation",
                url = "http://localhost:8080/swagger-ui/index.html#/"
        )
)
@SpringBootApplication
@EnableJpaAuditing
@EnableConfigurationProperties(AccountsContactInfoDto.class)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
