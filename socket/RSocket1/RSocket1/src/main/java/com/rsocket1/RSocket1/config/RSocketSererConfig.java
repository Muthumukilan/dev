package com.rsocket1.RSocket1.config;

import io.rsocket.core.Resume;
import org.springframework.boot.rsocket.server.RSocketServerCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class RSocketSererConfig {

    @Bean
    public RSocketServerCustomizer customizer(){
        return c->c.resume(resumeStat());
    }

    private Resume resumeStat(){
        return new Resume().sessionDuration(Duration.ofMinutes(5));
    }

}
