package com.fullstack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CustomermgntPostgresApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomermgntPostgresApplication.class, args);
	}

}
