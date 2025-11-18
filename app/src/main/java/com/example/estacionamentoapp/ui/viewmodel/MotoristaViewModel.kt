package com.example.estacionamentoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estacionamentoapp.data.model.Endereco
import com.example.estacionamentoapp.data.model.Motorista
import com.example.estacionamentoapp.data.repository.MotoristaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class MotoristaViewModel(private val repository: MotoristaRepository) : ViewModel() {

    private val _motoristas = MutableStateFlow<List<Motorista>>(emptyList())
    val motoristas: StateFlow<List<Motorista>> = _motoristas.asStateFlow()

    private val _endereco = MutableStateFlow<Endereco?>(null)
    val endereco: StateFlow<Endereco?> = _endereco.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllMotoristas()
                .catch { exception ->
                    // TODO: Tratar erro de forma apropriada para o usuário
                }
                .collect { motoristas ->
                    _motoristas.value = motoristas
                }
        }
    }

    fun insertMotorista(nome: String, cpf: String, cep: String) {
        viewModelScope.launch {
            val motorista = Motorista(nome = nome, cpf = cpf, cep = cep)
            repository.insert(motorista)
        }
    }

    fun updateMotorista(motorista: Motorista) {
        viewModelScope.launch {
            repository.update(motorista)
        }
    }

    fun deleteMotorista(motorista: Motorista) {
        viewModelScope.launch {
            repository.delete(motorista)
        }
    }

    fun buscarEndereco(cep: String) {
        viewModelScope.launch {
            try {
                // Limpa o endereço anterior
                _endereco.value = null
                // Busca o novo endereço
                _endereco.value = repository.getEndereco(cep)
            } catch (e: Exception) {
                // TODO: Tratar erro de busca de CEP
                _endereco.value = null
            }
        }
    }
}
