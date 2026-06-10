package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PamsApplication1Application {

	public static void main(String[] args) {
		SpringApplication.run(PamsApplication1Application.class, args);
	}

}
