package com.rsocket1.RSocket1.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Controller
public class BatcjJob {

    @MessageMapping("batch.request")
    public Mono<Void> submitJob(Mono<Integer> integerMono, RSocketRequester rSocketRequester){
        process(integerMono,rSocketRequester);
        return Mono.empty();
    }

    private void process(Mono<Integer> integerMono,RSocketRequester rSocketRequester){
        integerMono.delayElement(Duration.ofSeconds(10))
                .map(i->i*i*i)
                .flatMap(i->rSocketRequester.route("batch.response").data(i).send())
                .subscribe();
    }
}
