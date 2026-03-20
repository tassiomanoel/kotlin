package br.com.place.dto

import kotlinx.serialization.Serializable

@Serializable
data class EnderecoResponse (
    val cep: String,
    val logradouro: String,
    val complemento: String?,
    val unidade: String,
    val bairro: String,
    val localidade: String,
    val uf: String,
    val estado: String,
    val regiao: String,
    val ibge: String?,
    val gia: String?,
    val ddd: String?,
    val siafi: String?
)