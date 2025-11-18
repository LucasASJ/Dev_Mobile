package com.example.estacionamentoapp.screens.motoristas

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.estacionamentoapp.data.model.Motorista
import com.example.estacionamentoapp.ui.viewmodel.MotoristaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MotoristaScreen(
    viewModel: MotoristaViewModel,
    onBack: () -> Unit
) {
    val motoristas by viewModel.motoristas.collectAsState()
    var dialogOpen by remember { mutableStateOf(false) }
    var motoristaSelecionado by remember { mutableStateOf<Motorista?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Motoristas") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                motoristaSelecionado = null
                dialogOpen = true
            }) {
                Icon(Icons.Filled.Add, contentDescription = "Adicionar Motorista")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (motoristas.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Nenhum motorista cadastrado.")
                }
            } else {
                LazyColumn {
                    items(motoristas) { m ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Nome: ${m.nome}", style = MaterialTheme.typography.titleMedium)
                                    Text("CPF: ${m.cpf}", style = MaterialTheme.typography.bodyMedium)
                                    Text("CEP: ${m.cep}", style = MaterialTheme.typography.bodyMedium)
                                }

                                IconButton(onClick = {
                                    motoristaSelecionado = m
                                    dialogOpen = true
                                }) {
                                    Icon(Icons.Filled.Edit, contentDescription = "Editar")
                                }

                                IconButton(onClick = { viewModel.deleteMotorista(m) }) {
                                    Icon(
                                        Icons.Filled.Delete,
                                        contentDescription = "Excluir",
                                        tint = Color.Red
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (dialogOpen) {
        MotoristaFormDialog(
            motorista = motoristaSelecionado,
            viewModel = viewModel,
            onDismiss = { dialogOpen = false },
            onSave = { dialogOpen = false }
        )
    }
}

@Composable
fun MotoristaFormDialog(
    motorista: Motorista?,
    viewModel: MotoristaViewModel,
    onDismiss: () -> Unit,
    onSave: () -> Unit
) {
    var nome by remember { mutableStateOf(motorista?.nome ?: "") }
    var cpf by remember { mutableStateOf(motorista?.cpf ?: "") }
    var cep by remember { mutableStateOf(motorista?.cep ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (motorista == null) "Novo Motorista" else "Editar Motorista") },
        text = {
            Column {
                OutlinedTextField(
                    value = nome,
                    onValueChange = { nome = it },
                    label = { Text("Nome") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = cpf,
                    onValueChange = { cpf = it },
                    label = { Text("CPF") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = cep,
                    onValueChange = { cep = it },
                    label = { Text("CEP") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                if (motorista == null) {
                    viewModel.insertMotorista(nome, cpf, cep)
                } else {
                    val motoristaAtualizado = motorista.copy(nome = nome, cpf = cpf, cep = cep)
                    viewModel.updateMotorista(motoristaAtualizado)
                }
                onSave()
            }) {
                Text("Salvar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
