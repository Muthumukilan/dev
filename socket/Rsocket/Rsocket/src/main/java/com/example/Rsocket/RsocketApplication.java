package com.example.Rsocket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.messaging.rsocket.service.RSocketExchange;

@SpringBootApplication
public class RsocketApplication {

	public static void main(String[] args) {
		SpringApplication.run(RsocketApplication.class, args);
	}

}
