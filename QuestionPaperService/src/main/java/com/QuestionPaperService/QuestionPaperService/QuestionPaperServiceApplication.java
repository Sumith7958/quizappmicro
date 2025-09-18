package com.QuestionPaperService.QuestionPaperService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class QuestionPaperServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuestionPaperServiceApplication.class, args);
	}

}
