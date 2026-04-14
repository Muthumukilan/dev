package com.example.Rsocket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RSocketRestBridge {

    @Autowired
    private RSocketClientService clientService;

    @PostMapping("/fire")
    public String sendFire(@RequestBody String message) {
        clientService.sendFireAndForget(message);
        return "Message sent via RSocket";
    }
}