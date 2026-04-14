package com.rsocket1.RSocket1.services;

import com.rsocket1.RSocket1.dto.ChartData;
import com.rsocket1.RSocket1.dto.RequestDto;
import com.rsocket1.RSocket1.dto.ResponseDto;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
public class ComputeService {
    //ff
    public Mono<Void> fireAndForget(Mono<RequestDto> requestDto){
        return requestDto.doOnNext(System.out::println).then();
    }

    //request response
    public Mono<ResponseDto> requestResponse(Mono<RequestDto> requestDto){
        return requestDto.map(RequestDto::getInputData)
                .map(integer -> new ResponseDto(integer,integer*integer));
    }

    //rs
    public Flux<ResponseDto> responsoStream(RequestDto requestDto){
        return Flux.range(1,1000)
                .delayElements(Duration.ofSeconds(1))
                .map(i->new ResponseDto(i,i*requestDto.getInputData()));
    }

    //rc
    public Flux<ChartData> chart(Flux<RequestDto> requestDtoFlux){
        return requestDtoFlux.map(RequestDto::getInputData).delayElements(Duration.ofSeconds(2))
                .map(i->new ChartData(i,(i*i)+1));
    }
}
