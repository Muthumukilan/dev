package com.rsocket1.RSocket1;

import com.rsocket1.RSocket1.dto.ChartData;
import com.rsocket1.RSocket1.dto.RequestDto;
import com.rsocket1.RSocket1.dto.ResponseDto;
import com.rsocket1.RSocket1.dto.SetupData;
import com.rsocket1.RSocket1.enums.GussEnum;
import com.rsocket1.RSocket1.play.Player;
import io.rsocket.transport.netty.client.TcpClientTransport;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.messaging.rsocket.RSocketRequester;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Duration;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class RSocket2ApplicationTests {

	private RSocketRequester rSocketRequester;

	@Autowired
	private RSocketRequester.Builder builder;

	@BeforeAll
	public void setup(){
		SetupData setupData = new SetupData("Muthu","123");
		this.rSocketRequester=this.builder.setupData(setupData)
				.transport(TcpClientTransport.create("localhost",8080));
	}


	@RepeatedTest(5)
	public void rc(){
		Player player = new Player();
		Mono<Void> flux = this.rSocketRequester.route("guss.number")
				.data(player.gusses().delayElements(Duration.ofSeconds(1)))
				.retrieveFlux(GussEnum.class)
				.doOnNext(player.consume())
				.doFirst(player::play)
				.then();

		StepVerifier.create(flux).verifyComplete();
	}


}
