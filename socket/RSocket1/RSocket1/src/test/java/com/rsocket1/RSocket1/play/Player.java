package com.rsocket1.RSocket1.play;

import com.rsocket1.RSocket1.enums.GussEnum;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.function.Consumer;

public class Player {

    private final Sinks.Many<Integer> sinkMany = Sinks.many().unicast().onBackpressureBuffer();

    private int min=0;
    private int max=100;
    private int count=0;
    private int guss=0;

    public void play(){
        emit();
    }

    public void emit(){
        guss = min+(max - min)/2;
        this.sinkMany.tryEmitNext(guss);
    }

    public Flux<Integer> gusses(){
        return this.sinkMany.asFlux();
    }

    public Consumer<GussEnum> consume(){
        return this::guss;
    }

    public void guss(GussEnum gussEnum){
        count++;
        System.out.println("Count : "+count+" -> "+guss);
        if (GussEnum.CORRECT.equals(gussEnum)) {
            this.sinkMany.tryEmitComplete();
            return;
        }
        if(GussEnum.GREATER.equals(gussEnum))
            max=guss;

        else if (GussEnum.LESSER.equals(gussEnum))
            min=guss;

        this.emit();
    }
}
