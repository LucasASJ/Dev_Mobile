package com.example.estacionamentoapp.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.estacionamentoapp.data.AppDatabase
import com.example.estacionamentoapp.data.repository.MotoristaRepository
import com.example.estacionamentoapp.data.repository.VagaRepository
import com.example.estacionamentoapp.data.repository.VeiculoRepository
import com.example.estacionamentoapp.data.service.RetrofitInstance
import com.example.estacionamentoapp.ui.viewmodel.MotoristaViewModel
import com.example.estacionamentoapp.ui.viewmodel.VagaViewModel
import com.example.estacionamentoapp.ui.viewmodel.VeiculoViewModel

/**
 * Factory para criar instâncias de ViewModels.
 *
 * Esta abordagem centraliza a criação dos ViewModels e suas dependências (Repositories),
 * mantendo o código simples e organizado, ideal para um projeto de estudante sem
 * usar bibliotecas de injeção de dependência complexas.
 */
class EstacionamentoViewModelFactory(private val context: Context) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            // Se a classe requisitada for MotoristaViewModel...
            modelClass.isAssignableFrom(MotoristaViewModel::class.java) -> {
                // Cria o DAO, o serviço da API, o repositório e, finalmente, o ViewModel.
                val database = AppDatabase.getDatabase(context)
                val repository = MotoristaRepository(database.motoristaDao(), RetrofitInstance.api)
                MotoristaViewModel(repository) as T
            }
            // Se a classe requisitada for VeiculoViewModel...
            modelClass.isAssignableFrom(VeiculoViewModel::class.java) -> {
                val database = AppDatabase.getDatabase(context)
                val repository = VeiculoRepository(database.veiculoDao())
                VeiculoViewModel(repository) as T
            }
            // Se a classe requisitada for VagaViewModel...
            modelClass.isAssignableFrom(VagaViewModel::class.java) -> {
                val database = AppDatabase.getDatabase(context)
                val repository = VagaRepository(database.vagaDao())
                VagaViewModel(repository) as T
            }
            // Lança uma exceção se a classe do ViewModel for desconhecida.
            else -> throw IllegalArgumentException("Classe de ViewModel desconhecida: ${modelClass.name}")
        }
    }
}
