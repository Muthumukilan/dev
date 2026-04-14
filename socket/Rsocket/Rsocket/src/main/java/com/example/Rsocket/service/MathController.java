package com.example.Rsocket.service;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

@Controller
public class MathController {

    @MessageMapping("math.fire")
    public Mono<Void> handleFireAndForget(String input) {
        System.out.println("Received fire-and-forget: " + input);
        return Mono.empty();
    }
}
