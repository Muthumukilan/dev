package rsocket;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.rsocket.Payload;
import io.rsocket.RSocket;
import io.rsocket.core.RSocketClient;
import io.rsocket.core.RSocketConnector;
import io.rsocket.transport.netty.client.TcpClientTransport;
import io.rsocket.util.DefaultPayload;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import rsocket.dto.ChartDto;
import rsocket.dto.RequestDto;
import rsocket.dto.ResponseDto;
import rsocket.util.ObjectUtil;

import java.time.Duration;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class RsockeTest1 {
    private RSocketClient rSocket;

    @BeforeAll
    public void setup(){

        Mono<RSocket> monoRsocket= RSocketConnector.create().setupPayload(DefaultPayload.create("Muthu")).connect(TcpClientTransport.create("localhost",6565));

        this.rSocket=RSocketClient.from(monoRsocket);
    }

    @RepeatedTest(4)
    public void fireAndForget() throws JsonProcessingException {

        Payload payload = DefaultPayload.create(ObjectUtil.toPayload(new RequestDto(5)));
        Mono<Void> mono = this.rSocket.fireAndForget(Mono.just(payload));

        StepVerifier.create(mono).verifyComplete();
    }

    @Test
    public void requestResponse() throws JsonProcessingException {

        Payload payload = ObjectUtil.toPayload(new RequestDto(5));
        Mono<ResponseDto> mono = this.rSocket.requestResponse(Mono.just(payload))
                .map(payload1 -> ObjectUtil.toObject(payload1, ResponseDto.class))
                .doOnNext(System.out::println);

        StepVerifier.create(mono).expectNextCount(1).verifyComplete();
    }

    @Test
    public void requestStreame() {

        Payload payload = ObjectUtil.toPayload(new RequestDto(5));
        Flux<ResponseDto> flux = this.rSocket.requestStream(Mono.just(payload))
                .map(payload1 -> ObjectUtil.toObject(payload1, ResponseDto.class))
                .doOnNext(System.out::println).take(4);

        StepVerifier.create(flux).expectNextCount(4).verifyComplete();
    }

    @Test
    public void requestChannel() {
        Flux<Payload> fluxData = Flux.range(-10,21)
                .delayElements(Duration.ofMillis(500))
                .map(RequestDto::new)
                .map(ObjectUtil::toPayload);

        Flux<ChartDto> flux = this.rSocket.requestChannel(fluxData)
                .map(payload1 -> ObjectUtil.toObject(payload1, ChartDto.class))
                .doOnNext(System.out::println);

        StepVerifier.create(flux).expectNextCount(21).verifyComplete();
    }
}
