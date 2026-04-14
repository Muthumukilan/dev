package com.rsocket1.RSocket1;

import com.rsocket1.RSocket1.dto.RequestDto;
import com.rsocket1.RSocket1.dto.SetupData;
import com.rsocket1.RSocket1.enums.GussEnum;
import com.rsocket1.RSocket1.play.Player;
import io.rsocket.transport.netty.client.TcpClientTransport;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.rsocket.RSocketServerAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.test.context.TestPropertySource;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Duration;

@SpringBootTest
@TestPropertySource(properties =
		{
				"spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.rsocket.RSocketServerAutoConfiguration"
		}
)
class RSocket3ApplicationTests {

	@Autowired
	private RSocketRequester.Builder builder;



	@Test
	public void rc() throws InterruptedException {

		RSocketRequester rSocketRequester = this.builder
				.transport(TcpClientTransport.create("localhost", 8080));
		RSocketRequester rSocketRequester1=this.builder.setupRoute("math.connect.setup")
				.transport(TcpClientTransport.create("localhost",8080));

		rSocketRequester.route("math.service.print").data(new RequestDto(5)).send().subscribe();
		rSocketRequester1.route("math.service.print").data(new RequestDto(5)).send().subscribe();

		Thread.sleep(10000);
	}


}
