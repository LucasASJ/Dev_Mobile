package com.example.estacionamentoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacionamentoapp.data.model.Veiculo
import com.example.estacionamentoapp.data.repository.VeiculoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class VeiculoViewModel(private val repository: VeiculoRepository) : ViewModel() {

    private val _veiculos = MutableStateFlow<List<Veiculo>>(emptyList())
    val veiculos: StateFlow<List<Veiculo>> = _veiculos.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllVeiculos()
                .catch { exception ->
                    // TODO: Tratar erro
                }
                .collect { veiculos ->
                    _veiculos.value = veiculos
                }
        }
    }

    fun insertVeiculo(placa: String, modelo: String, cor: String, motoristaId: Long) {
        viewModelScope.launch {
            val veiculo = Veiculo(placa = placa, modelo = modelo, cor = cor, motoristaId = motoristaId)
            repository.insert(veiculo)
        }
    }

    fun updateVeiculo(veiculo: Veiculo) {
        viewModelScope.launch {
            repository.update(veiculo)
        }
    }

    fun deleteVeiculo(veiculo: Veiculo) {
        viewModelScope.launch {
            repository.delete(veiculo)
        }
    }
}
