package com.example.eggs;

import org.springframework.boot.SpringApplication;

public class TestEggsApplication {

	public static void main(String[] args) {
		SpringApplication.from(EggsApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
