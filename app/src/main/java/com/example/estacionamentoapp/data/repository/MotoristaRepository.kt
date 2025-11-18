package com.example.estacionamentoapp.data.repository

import com.example.estacionamentoapp.data.dao.MotoristaDao
import com.example.estacionamentoapp.data.model.Endereco
import com.example.estacionamentoapp.data.model.Motorista
import com.example.estacionamentoapp.data.service.ViaCepApiService
import kotlinx.coroutines.flow.Flow

class MotoristaRepository(
    private val motoristaDao: MotoristaDao,
    private val viaCepApiService: ViaCepApiService
) {

    fun getAllMotoristas(): Flow<List<Motorista>> = motoristaDao.getAllMotoristas()

    fun getMotoristaById(id: Long): Flow<Motorista?> = motoristaDao.getMotoristaById(id)

    suspend fun insert(motorista: Motorista) {
        motoristaDao.insert(motorista)
    }

    suspend fun update(motorista: Motorista) {
        motoristaDao.update(motorista)
    }

    suspend fun delete(motorista: Motorista) {
        motoristaDao.delete(motorista)
    }

    suspend fun getEndereco(cep: String): Endereco {
        return viaCepApiService.getEndereco(cep)
    }
}
