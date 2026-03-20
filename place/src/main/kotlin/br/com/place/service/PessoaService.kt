package br.com.place.service

import br.com.place.dto.PagedResponseDTO
import br.com.place.entity.Pessoa
import br.com.place.repository.PessoaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.toList
import org.springframework.data.domain.Pageable
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class PessoaService(
    private val pessoaRepository: PessoaRepository
) {

    suspend fun listarTodos(pageable: Pageable): PagedResponseDTO<Pessoa> {
        val offset = pageable.offset
        val limit = pageable.pageSize

        val content = pessoaRepository.findAllPaginated(offset, limit).toList()
        val total = pessoaRepository.countAll()

        val totalPages = if(total == 0L) 0 else ((total - 1) / limit + 1).toInt()

        return PagedResponseDTO(
            content = content,
            page = pageable.pageNumber,
            size = pageable.pageSize,
            totalElements = total,
            totalPages = totalPages,
            first = pageable.pageNumber == 0,
            last = pageable.pageNumber >= totalPages - 1
        )
    }

    suspend fun buscarPorId(id: Long): Pessoa = pessoaRepository.findById(id)
        ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Pessoa não encontrada: $id")

    suspend fun criar(pessoa: Pessoa): Pessoa = pessoaRepository.save(pessoa)

    suspend fun atualizar(id: Long, pessoaAtualizada: Pessoa): Pessoa {
        val existente = buscarPorId(id)
        val atualizada = existente.copy(
            nome = pessoaAtualizada.nome,
            idade = pessoaAtualizada.idade,
            endereco = pessoaAtualizada.endereco,
            telefone = pessoaAtualizada.telefone,
            rendaMensal = pessoaAtualizada.rendaMensal,
            estadoCivil = pessoaAtualizada.estadoCivil
        )
        return pessoaRepository.save(atualizada)
    }

    suspend fun deletar(id: Long) {
        if(!pessoaRepository.existsById(id)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "Pessoa não encontrada: $id")
        }
        pessoaRepository.deleteById(id)
    }

    suspend fun listarTodosNoPagination(): Flow<Pessoa> = pessoaRepository.findAll()
}