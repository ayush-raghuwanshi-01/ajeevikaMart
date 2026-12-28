package com.mapit.sup.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	@Value("${swagger.host:localhost:8080}")
	private String swaggerHost;

	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title("AajiveekaMart APIs").description("API Documentation").version("1.0")
				.contact(new Contact().name("").email("").url("")));
	}
	
//	@Bean
//	public OpenAPI customOpenAPI() {
//	    return new OpenAPI()
//	            .info(new Info()
//	                    .title("AajiveekaMart APIs")
//	                    .description("API Documentation")
//	                    .version("1.0")
//	                    .contact(new Contact()
//	                            .name("")
//	                            .email("")
//	                            .url("")))
//	            .servers(java.util.List.of(
//	                    new io.swagger.v3.oas.models.servers.Server()
//	                            .url("http://" + swaggerHost)
//	                            .description("API Server")
//	            ));
//	}
}
//package com.mapit.sup.config;
//
//import java.util.Collections;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import io.swagger.v3.oas.models.info.Contact;
//import springfox.documentation.builders.PathSelectors;
//import springfox.documentation.builders.RequestHandlerSelectors;
//import springfox.documentation.service.ApiInfo;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spring.web.plugins.Docket;
//import springfox.documentation.swagger2.annotations.EnableSwagger2;
//
//@Configuration
//@EnableSwagger2
//public class SwaggerConfig {
//
//    @Value("${swagger.host}")
//    private String swaggerHost;
//
////    @Value("${swagger.path}")
////    private String swaggerPath;
//
//    @Bean
//    public Docket api() {
//
//        return new Docket(DocumentationType.SWAGGER_2)
//                .host(swaggerHost)       
////                .pathMapping(swaggerPath)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage("com.mapit.sup"))
//                .paths(PathSelectors.any())
//                .build()
//                .apiInfo(apiInfo());
//    }
//
//    private ApiInfo apiInfo() {
//        return new ApiInfo(
//                "AajiveekaMart APIs",
//                "API Documentation",
//                "1.0",
//                "",
//                new Contact("", "", ""),
//                "",
//                "",
//                Collections.emptyList()
//        );
//    }
//}
//
//
////package com.mapit.sup.config;
////
////import com.google.common.base.Predicates; // Make sure you have the Guava dependency if you use this!
////import org.springframework.context.annotation.Bean;
////import org.springframework.context.annotation.Configuration;
////import springfox.documentation.builders.RequestHandlerSelectors;
////import springfox.documentation.spi.DocumentationType;
////import springfox.documentation.spring.web.plugins.Docket;
////import springfox.documentation.swagger2.annotations.EnableSwagger2;
////
////@Configuration
////@EnableSwagger2
////public class SwaggerConfig {
////
////	@Bean
////	public Docket api() {
////		return new Docket(DocumentationType.SWAGGER_2).select()
////				// HIGHLIGHT START
////				// Use Predicates.or() to combine two distinct package selections
////				.apis(Predicates.or(
////						//RequestHandlerSelectors.basePackage("com.mapit.sup.controller"),
////						RequestHandlerSelectors.basePackage("com.mapit.sup.trade.controller")))
////				// HIGHLIGHT END
////				.build();
////	}
////}