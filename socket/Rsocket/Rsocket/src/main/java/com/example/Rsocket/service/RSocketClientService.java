package com.example.Rsocket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class RSocketClientService {

    private final RSocketRequester.Builder builder;
    private RSocketRequester requester;

    @Autowired
    public RSocketClientService(RSocketRequester.Builder builder) {
        this.builder = builder;
    }

    private void ensureConnected() {
        if (requester == null) {
            this.requester = builder.connectTcp("localhost", 7000).block();
        }
    }

    public void sendFireAndForget(String data) {
        ensureConnected();
        requester.route("math.fire")
                .data(data)
                .send()
                .subscribe();
    }
}
