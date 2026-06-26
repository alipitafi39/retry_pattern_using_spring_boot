package com.retry_pattern;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class RetryPatternApplication {

	public static void main(String[] args) {
		SpringApplication.run(RetryPatternApplication.class, args);
	}

}
