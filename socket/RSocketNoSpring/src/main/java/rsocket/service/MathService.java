package rsocket.service;

import io.rsocket.Payload;
import io.rsocket.RSocket;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import rsocket.dto.ChartDto;
import rsocket.dto.RequestDto;
import rsocket.dto.ResponseDto;
import rsocket.util.ObjectUtil;

import java.time.Duration;

public class MathService implements RSocket {
    @Override
    public Mono<Void> fireAndForget(Payload payload) {
        System.out.println("Message form Socket : " + ObjectUtil.toObject(payload, RequestDto.class));
        return Mono.empty();
    }

    @Override
    public Flux<Payload> requestStream(Payload payload){
        RequestDto requestDto = ObjectUtil.toObject(payload,RequestDto.class);
        return Flux.range(1,10)
                .map(integer -> integer*requestDto.getInput())
                .map(integer -> new ResponseDto(requestDto.getInput(),integer))
                .delayElements(Duration.ofSeconds(1))
                .doOnNext(System.out::println)
                .doFinally(System.out::println)
                .map(ObjectUtil::toPayload);
    }

    @Override
    public Mono<Payload> requestResponse(Payload payload) {
        return Mono.fromCallable(() -> {
            RequestDto requestDto = ObjectUtil.toObject(payload, RequestDto.class);
            ResponseDto responseDto = new ResponseDto(requestDto.getInput(),requestDto.getInput() * requestDto.getInput());
            return ObjectUtil.toPayload(responseDto);
        });
    }

    @Override
    public Flux<Payload> requestChannel(Publisher<Payload> payloads) {
        return Flux.from(payloads)
                .map(payload -> ObjectUtil.toObject(payload, RequestDto.class))
                .map(RequestDto::getInput)
                .map(integer -> new ChartDto(integer,(integer*integer)+1))
                .map(ObjectUtil::toPayload);
    }
}
