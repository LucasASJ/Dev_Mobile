package com.example.estacionamentoapp.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.estacionamentoapp.data.model.Veiculo
import kotlinx.coroutines.flow.Flow

@Dao
interface VeiculoDao {

    @Insert
    suspend fun insert(veiculo: Veiculo)

    @Update
    suspend fun update(veiculo: Veiculo)

    @Delete
    suspend fun delete(veiculo: Veiculo)

    @Query("SELECT * FROM veiculos WHERE id = :id")
    fun getVeiculoById(id: Long): Flow<Veiculo?>

    @Query("SELECT * FROM veiculos ORDER BY modelo ASC")
    fun getAllVeiculos(): Flow<List<Veiculo>>
}
