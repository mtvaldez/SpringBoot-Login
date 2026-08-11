package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyJavaAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyJavaAppApplication.class, args);
	}

}

//TODO: Localhost url hardcodeado en CorsConfig.java

//TODO: Sacarle manager para generalizar esta wea

//TODO: Credenciales del admin default estan hardcodeadas