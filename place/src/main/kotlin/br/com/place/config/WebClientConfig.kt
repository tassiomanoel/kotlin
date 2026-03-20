package br.com.place.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.function.client.WebClient

@Configuration
class WebClientConfig {

    @Bean
    fun webClientDolar(): WebClient {
        return WebClient.builder()
            .baseUrl("https://viacep.com.br/ws/")
            .build()
    }

}