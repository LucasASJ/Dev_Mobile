package com.example.estacionamentoapp.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "veiculos",
    foreignKeys = [
        ForeignKey(
            entity = Motorista::class,
            parentColumns = ["id"],
            childColumns = ["motoristaId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Veiculo(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val placa: String,
    val modelo: String,
    val cor: String,
    val motoristaId: Long
)
