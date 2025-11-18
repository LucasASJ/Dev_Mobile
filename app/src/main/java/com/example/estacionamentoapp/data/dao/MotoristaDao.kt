package com.example.estacionamentoapp.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.estacionamentoapp.data.model.Motorista
import kotlinx.coroutines.flow.Flow

@Dao
interface MotoristaDao {

    @Insert
    suspend fun insert(motorista: Motorista)

    @Update
    suspend fun update(motorista: Motorista)

    @Delete
    suspend fun delete(motorista: Motorista)

    @Query("SELECT * FROM motoristas WHERE id = :id")
    fun getMotoristaById(id: Long): Flow<Motorista?>

    @Query("SELECT * FROM motoristas ORDER BY nome ASC")
    fun getAllMotoristas(): Flow<List<Motorista>>
}
