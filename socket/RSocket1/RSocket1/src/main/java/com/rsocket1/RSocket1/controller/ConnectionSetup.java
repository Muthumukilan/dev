package com.rsocket1.RSocket1.controller;

import com.rsocket1.RSocket1.dto.SetupData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.messaging.rsocket.annotation.ConnectMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

@Controller
public class ConnectionSetup {

    @Autowired
    private ClientManager clientManager;

//    @ConnectMapping
//    public Mono<Void> connectionSetup(SetupData setupData, RSocketRequester rSocketRequester){
//        System.out.println("Connection Done username:"+setupData.getUsername());
//        return setupData.getUsername()
//                .equals("Mutu")?
//                Mono.empty() :
//                Mono.fromRunnable(()->rSocketRequester.rsocketClient().dispose());
//    }

    @ConnectMapping
    public Mono<Void> noConnectionSetup(RSocketRequester rSocketRequester){
        System.out.println("No Connection Done");
        return Mono.empty();
    }

    @ConnectMapping("math.connect.setup")
    public Mono<Void> connectionSetup(RSocketRequester rSocketRequester){
        System.out.println("math service Connection Done");
        return Mono.fromRunnable(()->this.clientManager.add(rSocketRequester));
    }

}
