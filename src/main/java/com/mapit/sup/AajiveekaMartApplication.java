package com.mapit.sup;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@EnableScheduling
@SpringBootApplication(scanBasePackages = "com.mapit.sup")
public class AajiveekaMartApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		// FORCE LOAD Jasypt key BEFORE Spring starts (if needed)
		/*
		try {
			Class.forName("com.mapit.sup.config.JasyptStagingKeyLoader");
		} catch (ClassNotFoundException e) {
			throw new RuntimeException(e);
		}
		
		try {
			Class.forName("com.mapit.sup.config.JasyptFileKeyLoaderLocalEnv");
		} catch (ClassNotFoundException e) {
			throw new RuntimeException(e);
		}
		*/

		SpringApplication.run(AajiveekaMartApplication.class, args);
	}

	/**
	 * ModelMapper Bean for DTO mapping
	 */
	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}

	/**
	 * ObjectMapper Bean for JSON serialization/deserialization
	 * Configured to handle Java 8+ date/time types
	 */
	@Bean
	public ObjectMapper objectMapper() {
		ObjectMapper mapper = new ObjectMapper();
		mapper.registerModule(new JavaTimeModule());
		mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
		return mapper;
	}
	
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
	    return application.sources(AajiveekaMartApplication.class);
	}
}