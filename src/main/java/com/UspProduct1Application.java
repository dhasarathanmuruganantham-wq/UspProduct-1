package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class UspProduct1Application {

	public static void main(String[] args) {
		SpringApplication.run(UspProduct1Application.class, args);
	}
	@Bean 
	RestTemplate rest()
	{
		return new RestTemplate();
	}
}
