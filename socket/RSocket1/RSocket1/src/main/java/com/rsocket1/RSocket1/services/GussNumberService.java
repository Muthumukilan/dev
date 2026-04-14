package com.rsocket1.RSocket1.services;

import com.rsocket1.RSocket1.enums.GussEnum;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class GussNumberService {

    public Flux<GussEnum> play(Flux<Integer> flux){
        int serverNumber = ThreadLocalRandom.current().nextInt(1,100);
        System.out.println("serverNumber : "+serverNumber);
        return flux.map(i->process(i,serverNumber));
    }

    public GussEnum process(int palyerGuss,int serverNumber){
        if(palyerGuss>serverNumber){
            return GussEnum.GREATER;
        } else if (palyerGuss<serverNumber) {
            return GussEnum.LESSER;
        }
        else
            return GussEnum.CORRECT;
    }
}
