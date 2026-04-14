package com.rsocket1.RSocket1.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

@Controller
public class BatchController {

    @MessageMapping("batch.response")
    public Mono<Void> response(Mono<Integer> integerMono){
        return integerMono.doOnNext(i->System.out.println("client response:"+i)).then();
    }

}
