package com.example.pvbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;



@SpringBootApplication
@EnableScheduling




public class PvbackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(PvbackendApplication.class, args);
	}

}

