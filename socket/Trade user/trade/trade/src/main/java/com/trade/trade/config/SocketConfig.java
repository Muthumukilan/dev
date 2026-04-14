package com.trade.trade.config;

import org.springframework.context.annotation.Bean;
import org.springframework.messaging.rsocket.RSocketConnectorConfigurer;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.stereotype.Service;
import reactor.util.retry.Retry;

import java.time.Duration;

@Service
public class SocketConfig {

    @Bean
    public RSocketConnectorConfigurer connectorConfig(){
        return c->c.reconnect(retryStat());
    }

    private Retry retryStat(){
        return Retry.fixedDelay(20, Duration.ofSeconds(3));
    }
}
