package com.example.estacionamentoapp.data.repository

import com.example.estacionamentoapp.data.dao.VeiculoDao
import com.example.estacionamentoapp.data.model.Veiculo
import kotlinx.coroutines.flow.Flow

class VeiculoRepository(private val veiculoDao: VeiculoDao) {

    fun getAllVeiculos(): Flow<List<Veiculo>> = veiculoDao.getAllVeiculos()

    fun getVeiculoById(id: Long): Flow<Veiculo?> = veiculoDao.getVeiculoById(id)

    suspend fun insert(veiculo: Veiculo) {
        veiculoDao.insert(veiculo)
    }

    suspend fun update(veiculo: Veiculo) {
        veiculoDao.update(veiculo)
    }

    suspend fun delete(veiculo: Veiculo) {
        veiculoDao.delete(veiculo)
    }
}
