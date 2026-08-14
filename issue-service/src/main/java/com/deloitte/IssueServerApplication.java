package com.deloitte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@SpringBootApplication
@EnableFeignClients
public class IssueServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(IssueServerApplication.class, args);
	}
	
	@Bean
	OpenAPI IssueMicroserviceOpenAPI() {
		return new OpenAPI()
				.info(new Info().title("Issue Service")
						.description("Issue Microservice")
						.version("1.0"));
	}

}
