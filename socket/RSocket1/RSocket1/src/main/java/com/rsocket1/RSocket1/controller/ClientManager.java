package com.rsocket1.RSocket1.controller;

import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Service
public class ClientManager {

    private final Set<RSocketRequester> rSocketRequesters = Collections.synchronizedSet(new HashSet<>());

    public void add(RSocketRequester rSocketRequester){
        rSocketRequester.rsocket()
                .onClose()
                .doFirst(()->rSocketRequesters.add(rSocketRequester))
                .doFinally(s->{
                    System.out.println("finally");
                    rSocketRequesters.remove(rSocketRequester);
                })
                .subscribe();
    }

//    @Scheduled(fixedDelay = 1000)
//    public void print(){
//        System.out.println(rSocketRequesters);
//    }
}
