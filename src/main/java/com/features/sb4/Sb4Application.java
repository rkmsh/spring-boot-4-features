package com.features.sb4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.resilience.annotation.EnableResilientMethods;

@SpringBootApplication
@EnableResilientMethods
public class Sb4Application {

	public static void main(String[] args) {
		SpringApplication.run(Sb4Application.class, args);
	}

}
