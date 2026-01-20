package com.example.VHS;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.VHS"})
public class VHSApp {

	public static void main(String[] args) {
		SpringApplication.run(VHSApp.class, args);

		System.out.println("Hello, WORLD!");
	}

}
