package com.rsocket1.RSocket1;

import com.rsocket1.RSocket1.dto.RequestDto;
import com.rsocket1.RSocket1.dto.ResponseDto;
import io.rsocket.transport.netty.client.TcpClientTransport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.test.context.TestPropertySource;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import reactor.util.retry.Retry;

import java.time.Duration;

@SpringBootTest
@TestPropertySource(properties =
		{
				"spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.rsocket.RSocketServerAutoConfiguration"
		}
)
class RSocket4ApplicationTests {

	@Autowired
	private RSocketRequester.Builder builder;



	@Test
	public void rc() throws InterruptedException {

		RSocketRequester rSocketRequester = this.builder
				.rsocketConnector(c->c.reconnect(
						Retry.fixedDelay(10,Duration.ofSeconds(3))
								.doBeforeRetry(s->System.out.println("reconnecting"+s.totalRetries()))
				))
				.transport(TcpClientTransport.create("localhost", 8080));

		for(int i=0;i<10;i++){
			Mono<ResponseDto> mono = rSocketRequester
					.route("math.service.rr")
					.data(new RequestDto(i))
					.retrieveMono(ResponseDto.class)
					.doOnNext(System.out::println);

			StepVerifier.create(mono).expectNextCount(1).verifyComplete();

			Thread.sleep(5000);

		}

	}


}
