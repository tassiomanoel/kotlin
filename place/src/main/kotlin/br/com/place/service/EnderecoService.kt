package br.com.place.service

import br.com.place.dto.EnderecoResponse
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Mono

@Service
class EnderecoService(private val webClient: WebClient) {

    fun getEnderecoPorCep(cep: String): Mono<EnderecoResponse> {
        return webClient.get()
            .uri("{cep}/json/", cep)
            .retrieve()
            .bodyToMono(EnderecoResponse::class.java)
            .onErrorMap { error ->
                RuntimeException("Falha ao obter endereço ${error.message} ", error)
            }
    }
}