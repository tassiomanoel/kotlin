package br.com.place.repository

import br.com.place.entity.Pessoa
import kotlinx.coroutines.flow.Flow
import org.springframework.data.r2dbc.repository.Query
import org.springframework.data.repository.kotlin.CoroutineCrudRepository

interface PessoaRepository: CoroutineCrudRepository<Pessoa, Long> {

    @Query("Select * From pessoas order by nome OFFSET :offset LIMIT :limit")
    fun findAllPaginated(offset: Long, limit: Int): Flow<Pessoa>

    @Query("Select Count(*) From pessoas")
    suspend fun countAll(): Long
}