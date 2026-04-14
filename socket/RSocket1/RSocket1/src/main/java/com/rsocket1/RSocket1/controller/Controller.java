package com.rsocket1.RSocket1.controller;

import com.rsocket1.RSocket1.dto.ChartData;
import com.rsocket1.RSocket1.dto.RequestDto;
import com.rsocket1.RSocket1.dto.ResponseDto;
import com.rsocket1.RSocket1.services.ComputeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@org.springframework.stereotype.Controller
public class Controller {

    @Autowired
    private ComputeService computeService;

    @MessageMapping("math.service.print")
    public Mono<Void> ff(Mono<RequestDto> requestDtoMono){
        return computeService.fireAndForget(requestDtoMono);
    }

    @MessageMapping("math.service.rr")
    public Mono<ResponseDto> rr(Mono<RequestDto> requestDtoMono){
        return computeService.requestResponse(requestDtoMono);
    }

    @MessageMapping("math.service.rs")
    public Flux<ResponseDto> rs(Mono<RequestDto> requestDtoMono){
        return requestDtoMono.flatMapMany(computeService::responsoStream);
    }

    @MessageMapping("math.service.rc")
    public Flux<ChartData> rc(Flux<RequestDto> requestDtoMono){
        return computeService.chart(requestDtoMono);
    }
}
