package com.adriane.santa_whatsapp_message.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SwaggerConfig
{
	@Bean
	public OpenAPI springShopOpenAPI() {
		return new OpenAPI()
			  .info(new Info().title("Santa WhatsApp Message APIs Swagger")
					.contact(new Contact())
					.description("Restful APIs for the Santa WhatsApp App")
					.version("v1.0.0")
				    .contact(new Contact().name("Adriane Lam").email("adrianelam901@gmail.com").url("Your Website URl"))
			  )
			  .externalDocs(new ExternalDocumentation()
					.description("GitHub")
					.url("https://github.com/FongWaiLam/Santa-WhatsApp-Message"));
	}
}








