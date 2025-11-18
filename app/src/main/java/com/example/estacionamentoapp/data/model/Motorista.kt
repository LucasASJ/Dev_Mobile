package com.example.estacionamentoapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "motoristas")
data class Motorista(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nome: String,
    val cpf: String,
    val cep: String
)
