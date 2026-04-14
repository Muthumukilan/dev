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

public class MathServiceRestrict extends MathService {
    @Override
    public Mono<Void> fireAndForget(Payload payload) {
        return Mono.empty();
    }

    @Override
    public Flux<Payload> requestStream(Payload payload) {
        return super.requestStream(payload).take(3);
    }

    @Override
    public Mono<Payload> requestResponse(Payload payload) {
        return Mono.empty();
    }

    @Override
    public Flux<Payload> requestChannel(Publisher<Payload> payloads) {
        return super.requestChannel(payloads);
    }
}
