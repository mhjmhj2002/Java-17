package com.example.testrunner;

import org.springframework.boot.SpringApplication;

public class TestTestRunnerApplication {

	public static void main(String[] args) {
		SpringApplication.from(TestRunnerApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
