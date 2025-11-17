package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyJavaAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyJavaAppApplication.class, args);
	}

}

//TODO: terminar el tema de SecurityConfig {CORS}
//TODO: Poner el url del front en el corsConfig
//TODO: Ver como hacer para ponerle un manager al usuario cuando se crea
// Credenciales del admin default estan hardcodeadas