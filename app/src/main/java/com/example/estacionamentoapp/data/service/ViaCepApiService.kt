package com.example.estacionamentoapp.data.service

import com.example.estacionamentoapp.data.model.Endereco
import retrofit2.http.GET
import retrofit2.http.Path

interface ViaCepApiService {

    @GET("{cep}/json/")
    suspend fun getEndereco(@Path("cep") cep: String): Endereco

}
