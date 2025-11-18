package com.example.estacionamentoapp.data.repository

import com.example.estacionamentoapp.data.dao.VagaDao
import com.example.estacionamentoapp.data.model.Vaga
import kotlinx.coroutines.flow.Flow

class VagaRepository(private val vagaDao: VagaDao) {

    fun getAllVagas(): Flow<List<Vaga>> = vagaDao.getAllVagas()

    fun getVagasLivres(): Flow<List<Vaga>> = vagaDao.getVagasLivres()

    fun getVagaById(id: Long): Flow<Vaga?> = vagaDao.getVagaById(id)

    suspend fun insert(vaga: Vaga) {
        vagaDao.insert(vaga)
    }

    suspend fun update(vaga: Vaga) {
        vagaDao.update(vaga)
    }

    suspend fun delete(vaga: Vaga) {
        vagaDao.delete(vaga)
    }
}
