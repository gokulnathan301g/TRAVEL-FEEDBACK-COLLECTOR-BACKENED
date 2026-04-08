package com.travel.feedback;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FeedbackApplication {

	public static void main(String[] args) {
		System.out.println("Starting FeedbackApplication...");
		SpringApplication.run(FeedbackApplication.class, args);
		System.out.println("FeedbackApplication started.");
	}

}
