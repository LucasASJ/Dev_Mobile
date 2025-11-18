package com.example.estacionamentoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacionamentoapp.data.model.Vaga
import com.example.estacionamentoapp.data.repository.VagaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class VagaViewModel(private val repository: VagaRepository) : ViewModel() {

    private val _vagas = MutableStateFlow<List<Vaga>>(emptyList())
    val vagas: StateFlow<List<Vaga>> = _vagas.asStateFlow()

    private val _vagasLivres = MutableStateFlow<List<Vaga>>(emptyList())
    val vagasLivres: StateFlow<List<Vaga>> = _vagasLivres.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllVagas()
                .catch { exception ->
                    // TODO: Tratar erro
                }
                .collect { vagas ->
                    _vagas.value = vagas
                }
        }

        viewModelScope.launch {
            repository.getVagasLivres()
                .catch { exception ->
                    // TODO: Tratar erro
                }
                .collect { vagas ->
                    _vagasLivres.value = vagas
                }
        }
    }

    fun insertVaga(numero: Int) {
        viewModelScope.launch {
            val vaga = Vaga(numero = numero, ocupada = false, veiculoId = null)
            repository.insert(vaga)
        }
    }

    fun ocuparVaga(vaga: Vaga, veiculoId: Long) {
        viewModelScope.launch {
            val vagaOcupada = vaga.copy(ocupada = true, veiculoId = veiculoId)
            repository.update(vagaOcupada)
        }
    }

    fun liberarVaga(vaga: Vaga) {
        viewModelScope.launch {
            val vagaLivre = vaga.copy(ocupada = false, veiculoId = null)
            repository.update(vagaLivre)
        }
    }

    fun deleteVaga(vaga: Vaga) {
        viewModelScope.launch {
            repository.delete(vaga)
        }
    }
}
