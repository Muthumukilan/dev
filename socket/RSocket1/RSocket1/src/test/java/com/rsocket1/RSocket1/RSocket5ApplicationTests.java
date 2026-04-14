package com.rsocket1.RSocket1;

import com.rsocket1.RSocket1.dto.ChartData;
import com.rsocket1.RSocket1.dto.RequestDto;
import com.rsocket1.RSocket1.dto.ResponseDto;
import io.rsocket.core.Resume;
import io.rsocket.transport.netty.client.TcpClientTransport;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.test.context.TestPropertySource;
import reactor.core.publisher.Flux;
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
class RSocket5ApplicationTests {

	@Autowired
	private RSocketRequester.Builder builder;



	@Test
	public void rc() throws InterruptedException {

		RSocketRequester rSocketRequester = this.builder
				.rsocketConnector(c->c
						.resume(resumeStat())
						.reconnect(retryStr()))
				.transport(TcpClientTransport.create("localhost", 6566));

		Flux<ResponseDto> flux = rSocketRequester.route("math.service.rs")
				.data(new RequestDto(5))
				.retrieveFlux(ResponseDto.class)
				.doOnNext(System.out::println);

		StepVerifier.create(flux).expectNextCount(1000).verifyComplete();

	}

	private Resume resumeStat(){
		return new Resume().retry(Retry.fixedDelay(2000,Duration.ofSeconds(2)).doBeforeRetry(s->System.out.println("Resume Retry : "+s.totalRetriesInARow())));
	}

	public Retry retryStr(){
		return Retry.
				fixedDelay(100,Duration.ofSeconds(1)).
				doBeforeRetry(s->System.out.println("Retry count : "+s.totalRetriesInARow()));
	}
}
