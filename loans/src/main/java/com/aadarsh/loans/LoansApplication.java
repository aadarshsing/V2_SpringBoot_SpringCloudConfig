package com.aadarsh.loans;

import com.aadarsh.loans.dto.LoansContactInfoDto;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@EnableConfigurationProperties(LoansContactInfoDto.class)
@OpenAPIDefinition(
        info =  @Info(
                title = "Loan Microservices REST APIs documentation",
                description = "LaxmiCheatFund Loan Microservice",
                version = "V1",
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
                description = "LaxiCheatFund Loan  Microservices API Documentation",
                url = "http://localhost:8080/swagger-ui/index.html#/"
        )
)
public class LoansApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoansApplication.class, args);
	}

}
