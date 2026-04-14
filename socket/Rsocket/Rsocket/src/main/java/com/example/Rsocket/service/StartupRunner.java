package com.example.Rsocket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    @Autowired
    private RSocketClientService clientService;

    @Override
    public void run(String... args) throws Exception {
        clientService.sendFireAndForget("Test message from client");
    }
}
