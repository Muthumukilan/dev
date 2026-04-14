package com.rsocket1.RSocket1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class RSocket1Application {

	public static void main(String[] args) {
		SpringApplication.run(RSocket1Application.class, args);
	}

}
