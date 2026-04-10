package com.example.productcatalogservice.webClients;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class FakeApiClient {

    @Bean
    public WebClient webClient(){
        return WebClient.builder().baseUrl("https://fakestoreapi.com").build();
    }
}
