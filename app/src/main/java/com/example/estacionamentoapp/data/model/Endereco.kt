package com.example.estacionamentoapp.data.model

import com.google.gson.annotations.SerializedName

/**
 * Classe de dados para representar a resposta da API ViaCEP.
 */
data class Endereco(
    val cep: String,
    val logradouro: String,
    val complemento: String,
    val bairro: String,
    @SerializedName("localidade") val cidade: String,
    @SerializedName("uf") val estado: String
)
