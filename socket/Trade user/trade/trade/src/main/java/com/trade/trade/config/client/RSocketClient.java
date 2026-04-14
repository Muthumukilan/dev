package com.trade.trade.config.client;

import com.trade.trade.config.SocketConfig;
import com.trade.trade.response.StockResponse;
import io.rsocket.transport.netty.client.TcpClientTransport;
import io.rsocket.transport.netty.client.WebsocketClientTransport;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.messaging.rsocket.RSocketConnectorConfigurer;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeType;

import java.net.URI;
import java.util.List;

@Service
public class RSocketClient {

    private List<StockResponse> latestStockData;

    private RSocketRequester rSocketRequester;

    public RSocketClient(RSocketRequester.Builder builder, RSocketConnectorConfigurer config){
        this.rSocketRequester= builder
                .dataMimeType(MimeType.valueOf("application/json"))
                .connect(WebsocketClientTransport.create(
                        URI.create("ws://localhost:8070/")
                )).block();
    }


    public void getStockData(){
        rSocketRequester.route("stock.data")
                .retrieveFlux(new ParameterizedTypeReference<List<StockResponse>>() {})
                .doOnNext(list->{
                    this.latestStockData = list;
                    System.out.println();
                    list.forEach(System.out::println);
        }).blockLast();
    }



}
