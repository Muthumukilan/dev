package com.rsocket1.RSocket1;

import com.rsocket1.RSocket1.dto.ChartData;
import com.rsocket1.RSocket1.dto.RequestDto;
import com.rsocket1.RSocket1.dto.ResponseDto;
import io.rsocket.transport.netty.client.TcpClientTransport;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.messaging.rsocket.RSocketRequester;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class RSocket1ApplicationTests {

	private RSocketRequester rSocketRequester;

	@Autowired
	private RSocketRequester.Builder builder;

	@BeforeAll
	public void setup(){
		this.rSocketRequester=this.builder.transport(TcpClientTransport.create("localhost",8080));
	}

	@Test
	public void ff(){
		Mono<Void> mono=this.rSocketRequester.route("math.service.print").data(new RequestDto(5)).send();

		StepVerifier.create(mono).verifyComplete();
	}
	@Test
	public void rr(){
		Mono<ResponseDto> mono=this.rSocketRequester.route("math.service.rr").data(new RequestDto(5)).retrieveMono(ResponseDto.class).doOnNext(System.out::println);

		StepVerifier.create(mono).expectNextCount(1).verifyComplete();
	}
	@Test
	public void rs(){
		Flux<ResponseDto> flux=this.rSocketRequester.route("math.service.rs").data(new RequestDto(5)).retrieveFlux(ResponseDto.class).doOnNext(System.out::println);

		StepVerifier.create(flux).expectNextCount(10).verifyComplete();
	}

	@Test
	public void rc(){
		Flux<RequestDto> requestDtoFlux = Flux.range(-10,21).map(RequestDto::new);
		Flux<ChartData> flux=this.rSocketRequester
				.route("math.service.rc")
				.data(requestDtoFlux)
				.retrieveFlux(ChartData.class)
				.doOnNext(System.out::println);

		StepVerifier.create(flux).expectNextCount(21).verifyComplete();
	}


}
