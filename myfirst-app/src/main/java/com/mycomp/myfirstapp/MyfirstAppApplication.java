package com.mycomp.myfirstapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyfirstAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyfirstAppApplication.class, args);
		System.err.println("Application Started...");
	}

}
