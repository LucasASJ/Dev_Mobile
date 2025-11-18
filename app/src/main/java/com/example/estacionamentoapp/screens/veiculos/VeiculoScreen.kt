package com.example.estacionamentoapp.screens.veiculos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.estacionamentoapp.data.model.Motorista
import com.example.estacionamentoapp.data.model.Veiculo
import com.example.estacionamentoapp.ui.viewmodel.MotoristaViewModel
import com.example.estacionamentoapp.ui.viewmodel.VeiculoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VeiculoScreen(
    veiculoViewModel: VeiculoViewModel,
    motoristaViewModel: MotoristaViewModel,
    onNavigateToVagas: () -> Unit,
    onNavigateToMotoristas: () -> Unit
) {
    val veiculos by veiculoViewModel.veiculos.collectAsState()
    val motoristas by motoristaViewModel.motoristas.collectAsState()
    var dialogOpen by remember { mutableStateOf(false) }
    var veiculoSelecionado by remember { mutableStateOf<Veiculo?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gerenciar Veículos") },
                actions = {
                    TextButton(onClick = onNavigateToVagas) { Text("Vagas") }
                    TextButton(onClick = onNavigateToMotoristas) { Text("Motoristas") }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                veiculoSelecionado = null
                dialogOpen = true
            }) {
                Icon(Icons.Filled.Add, contentDescription = "Novo Veículo")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (veiculos.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Nenhum veículo cadastrado.")
                }
            } else {
                LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
                    items(veiculos) { veiculo ->
                        VeiculoCard(veiculo, motoristas, onEdit = {
                            veiculoSelecionado = veiculo
                            dialogOpen = true
                        }, onDelete = {
                            veiculoViewModel.deleteVeiculo(veiculo)
                        })
                    }
                }
            }
        }
    }

    if (dialogOpen) {
        VeiculoFormDialog(
            veiculo = veiculoSelecionado,
            veiculoViewModel = veiculoViewModel,
            motoristas = motoristas,
            onDismiss = { dialogOpen = false },
            onSave = { dialogOpen = false }
        )
    }
}

@Composable
private fun VeiculoCard(
    veiculo: Veiculo,
    motoristas: List<Motorista>,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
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
                val motorista = motoristas.find { it.id == veiculo.motoristaId }?.nome ?: "Não encontrado"
                Text("Placa: ${veiculo.placa}", style = MaterialTheme.typography.titleLarge)
                Text("Modelo: ${veiculo.modelo} - Cor: ${veiculo.cor}")
                Text("Motorista: $motorista", style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = onEdit) {
                Icon(Icons.Filled.Edit, contentDescription = "Editar")
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, contentDescription = "Excluir", tint = Color.Red)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun VeiculoFormDialog(
    veiculo: Veiculo?,
    veiculoViewModel: VeiculoViewModel,
    motoristas: List<Motorista>,
    onDismiss: () -> Unit,
    onSave: () -> Unit
) {
    var placa by remember { mutableStateOf(veiculo?.placa ?: "") }
    var modelo by remember { mutableStateOf(veiculo?.modelo ?: "") }
    var cor by remember { mutableStateOf(veiculo?.cor ?: "") }

    var expanded by remember { mutableStateOf(false) }
    val motoristaInicial = motoristas.find { it.id == veiculo?.motoristaId }
    var motoristaSelecionado by remember { mutableStateOf(motoristaInicial) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (veiculo == null) "Novo Veículo" else "Editar Veículo") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(placa, { placa = it }, label = { Text("Placa") })
                OutlinedTextField(modelo, { modelo = it }, label = { Text("Modelo") })
                OutlinedTextField(cor, { cor = it }, label = { Text("Cor") })

                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                    OutlinedTextField(
                        value = motoristaSelecionado?.nome ?: "Selecione um motorista",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Motorista") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        motoristas.forEach { m ->
                            DropdownMenuItem(
                                text = { Text("${m.nome} (${m.cpf})") },
                                onClick = {
                                    motoristaSelecionado = m
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                motoristaSelecionado?.let { motorista ->
                    if (veiculo == null) {
                        veiculoViewModel.insertVeiculo(placa, modelo, cor, motorista.id)
                    } else {
                        val veiculoAtualizado = veiculo.copy(placa = placa, modelo = modelo, cor = cor, motoristaId = motorista.id)
                        veiculoViewModel.updateVeiculo(veiculoAtualizado)
                    }
                    onSave()
                }
            }) {
                Text("Salvar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
