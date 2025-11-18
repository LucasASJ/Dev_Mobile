package com.example.estacionamentoapp.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "vagas",
    foreignKeys = [
        ForeignKey(
            entity = Veiculo::class,
            parentColumns = ["id"],
            childColumns = ["veiculoId"],
            onDelete = ForeignKey.SET_NULL
        )
    ]
)
data class Vaga(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val numero: Int,
    val ocupada: Boolean = false,
    val veiculoId: Long? = null
)
