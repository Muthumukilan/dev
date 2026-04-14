package com.rsocket1.RSocket1.controller;

import com.rsocket1.RSocket1.enums.GussEnum;
import com.rsocket1.RSocket1.services.GussNumberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

@Controller
public class GussNumberController {

    @Autowired
    private GussNumberService gussNumberService;

    @MessageMapping("guss.number")
    public Flux<GussEnum> gussController(Flux<Integer> flux){
        return gussNumberService.play(flux);
    }

}
