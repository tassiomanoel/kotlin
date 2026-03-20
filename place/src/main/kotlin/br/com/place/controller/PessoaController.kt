package br.com.place.controller

import br.com.place.dto.PagedResponseDTO
import br.com.place.entity.Pessoa
import br.com.place.service.PessoaService
import jakarta.validation.Valid
import kotlinx.coroutines.flow.Flow
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.web.PageableDefault
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/pessoas")
class PessoaController(
    private val pessoaService: PessoaService
) {

    @GetMapping
    suspend fun listar(@RequestParam(defaultValue = "0") page: Int,
                       @RequestParam(defaultValue = "10") size: Int,
                       @RequestParam(defaultValue = "nome,asc") sort: String):
            PagedResponseDTO<Pessoa> {

        val sortObj = Sort.by(
            sort.split(",").let{parts ->
                if(parts.size == 2) {
                    Sort.Order(if(parts[1] == "desc") Sort.Direction.DESC else Sort.Direction.ASC, parts[0])
                } else {
                    Sort.Order.asc(parts[0])
                }
            }
        )
        val pageable = PageRequest.of(page, size, sortObj)

        return pessoaService.listarTodos(pageable)
    }

    @GetMapping("/{id}")
    suspend fun buscarPorId(@PathVariable id: Long): ResponseEntity<Pessoa> {
        val pessoa = pessoaService.buscarPorId(id)
        return ResponseEntity.ok(pessoa)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    suspend fun criar(@RequestBody @Valid pessoa: Pessoa): Pessoa = pessoaService.criar(pessoa)

    @PutMapping("/{id}")
    suspend fun atualizar(@PathVariable id: Long, @RequestBody @Valid pessoa: Pessoa): Pessoa = pessoaService.atualizar(id,pessoa)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    suspend fun deletar(@PathVariable id: Long) = pessoaService.deletar(id)

    @GetMapping("/listar-no-pagination")
    suspend fun listarTodosNoPagination(): Flow<Pessoa> = pessoaService.listarTodosNoPagination()
}