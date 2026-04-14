package com.stock.stockMS;

import com.stock.stockMS.model.Stocks;
import io.rsocket.transport.netty.client.TcpClientTransport;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.messaging.rsocket.RSocketRequester;

import java.util.List;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class StockMsApplicationTests {
	private RSocketRequester rSocketRequester;

	@Autowired
	private RSocketRequester.Builder builder;

	@BeforeAll
	public void setup() {
		this.rSocketRequester = this.builder
				.connectTcp("localhost", 8070)
				.block(); // ✅ Wait until connected
	}

	@Test
	void testStockStream() {
		this.rSocketRequester
				.route("stock.data")
					.retrieveFlux(new ParameterizedTypeReference<List<Stocks>>() {})
				.take(500) // ✅ limit the number of lists to 5 for testing
				.doOnNext(list -> {
					System.out.println("Stock List:");
					list.forEach(System.out::println);
				})
				.blockLast(); // ✅ Trigger the stream
	}

}
