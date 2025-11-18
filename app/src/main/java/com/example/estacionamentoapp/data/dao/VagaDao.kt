package com.example.estacionamentoapp.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.estacionamentoapp.data.model.Vaga
import kotlinx.coroutines.flow.Flow

@Dao
interface VagaDao {

    @Insert
    suspend fun insert(vaga: Vaga)

    @Update
    suspend fun update(vaga: Vaga)

    @Delete
    suspend fun delete(vaga: Vaga)

    @Query("SELECT * FROM vagas WHERE id = :id")
    fun getVagaById(id: Long): Flow<Vaga?>

    @Query("SELECT * FROM vagas ORDER BY numero ASC")
    fun getAllVagas(): Flow<List<Vaga>>

    @Query("SELECT * FROM vagas WHERE ocupada = 0 ORDER BY numero ASC")
    fun getVagasLivres(): Flow<List<Vaga>>
}
