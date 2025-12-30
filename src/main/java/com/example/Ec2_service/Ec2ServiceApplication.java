package com.example.Ec2_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ec2ServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Ec2ServiceApplication.class, args);
		System.out.println("application is running");
	}

}
