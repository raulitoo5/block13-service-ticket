package org.example.tickets.exception.config;

import org.example.tickets.exception.CustomErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// If I don´t do that I will get an error because I can´t instanciate an interface
@Configuration
public class Config {
    @Bean
    public CustomErrorDecoder errorDecoder() {
        return new CustomErrorDecoder();
    }
}
