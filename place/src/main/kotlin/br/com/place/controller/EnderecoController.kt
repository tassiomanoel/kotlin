package br.com.place.controller

import br.com.place.dto.EnderecoResponse
import br.com.place.service.EnderecoService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
@RequestMapping("/api/endereco")
class EnderecoController(private val enderecoService: EnderecoService) {

    @GetMapping("/{cep}")
    fun getEnderecoPorCep(@PathVariable cep: String): Mono<ResponseEntity<EnderecoResponse>> {
        return enderecoService.getEnderecoPorCep(cep)
            .map {ResponseEntity.ok(it)}
            .defaultIfEmpty(ResponseEntity.notFound().build())
    }

}