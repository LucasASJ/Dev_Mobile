package com.example.estacionamentoapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.estacionamentoapp.data.dao.MotoristaDao
import com.example.estacionamentoapp.data.dao.VagaDao
import com.example.estacionamentoapp.data.dao.VeiculoDao
import com.example.estacionamentoapp.data.model.Motorista
import com.example.estacionamentoapp.data.model.Vaga
import com.example.estacionamentoapp.data.model.Veiculo

@Database(entities = [Motorista::class, Veiculo::class, Vaga::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun motoristaDao(): MotoristaDao
    abstract fun veiculoDao(): VeiculoDao
    abstract fun vagaDao(): VagaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "estacionamento_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
