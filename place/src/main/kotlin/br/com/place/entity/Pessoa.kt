package br.com.place.entity

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.PositiveOrZero
import jakarta.validation.constraints.Size
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table

@Table("pessoas")
data class Pessoa(

    @Id
    val id: Long? = null,

    @field:NotBlank(message = "Nome é obrigatório")
    @field:Size(min = 3, max = 100)
    val nome: String,

    @field:Positive(message = "Idade deve ser positiva")
    val idade: Int,

    @field:NotBlank
    val endereco: String,

    @field:Pattern(regexp = "\\(\\d{2}\\)\\s?\\d{4,5}-\\d{4}")
    val telefone: String,

    @field:PositiveOrZero
    val rendaMensal: Double,

    @field:NotBlank
    val estadoCivil: String
)