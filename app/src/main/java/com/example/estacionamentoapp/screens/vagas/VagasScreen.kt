package com.example.estacionamentoapp.screens.vagas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.estacionamentoapp.data.model.Vaga
import com.example.estacionamentoapp.data.model.Veiculo
import com.example.estacionamentoapp.ui.viewmodel.VagaViewModel
import com.example.estacionamentoapp.ui.viewmodel.VeiculoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VagasScreen(
    vagaViewModel: VagaViewModel,
    veiculoViewModel: VeiculoViewModel,
    onBack: () -> Unit
) {
    val vagas by vagaViewModel.vagas.collectAsState()
    val veiculos by veiculoViewModel.veiculos.collectAsState()

    var showDialog by remember { mutableStateOf(false) }
    var vagaSelecionada by remember { mutableStateOf<Vaga?>(null) }

    // Inicia a adição de vagas apenas uma vez, se estiverem vazias.
    LaunchedEffect(key1 = vagas) {
        if (vagas.isEmpty()) {
            for (i in 1..20) { // Adiciona 20 vagas como exemplo
                vagaViewModel.insertVaga(i)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Vagas do Estacionamento") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Voltar") } }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding), contentPadding = PaddingValues(16.dp)) {
            items(vagas) { vaga ->
                VagaCard(
                    vaga = vaga,
                    veiculos = veiculos,
                    onLiberarVaga = { vagaViewModel.liberarVaga(vaga) },
                    onOcuparVaga = {
                        vagaSelecionada = vaga
                        showDialog = true
                    }
                )
            }
        }
    }

    if (showDialog) {
        OcuparVagaDialog(
            vaga = vagaSelecionada!!,
            veiculosDisponiveis = veiculos.filter { v -> vagas.none { it.veiculoId == v.id } },
            onConfirm = { veiculo ->
                vagaViewModel.ocuparVaga(vagaSelecionada!!, veiculo.id)
                showDialog = false
                vagaSelecionada = null
            },
            onDismiss = {
                showDialog = false
                vagaSelecionada = null
            }
        )
    }
}

@Composable
private fun VagaCard(
    vaga: Vaga,
    veiculos: List<Veiculo>,
    onLiberarVaga: () -> Unit,
    onOcuparVaga: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Vaga: ${vaga.numero}", style = MaterialTheme.typography.titleLarge)
                if (vaga.ocupada) {
                    val veiculo = veiculos.find { it.id == vaga.veiculoId }
                    Text("Status: Ocupada", color = Color.Red)
                    Text("Veículo: ${veiculo?.placa ?: "-"} - ${veiculo?.modelo ?: ""}")
                } else {
                    Text("Status: Livre", color = Color(0xFF008000))
                }
            }
            if (vaga.ocupada) {
                Button(onClick = onLiberarVaga) { Text("Liberar") }
            } else {
                Button(onClick = onOcuparVaga) { Text("Ocupar") }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OcuparVagaDialog(
    vaga: Vaga,
    veiculosDisponiveis: List<Veiculo>,
    onConfirm: (Veiculo) -> Unit,
    onDismiss: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var veiculoSelecionado by remember { mutableStateOf<Veiculo?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ocupar Vaga ${vaga.numero}") },
        text = {
            Column {
                Text("Selecione um veículo para estacionar:")
                Spacer(modifier = Modifier.height(16.dp))

                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                    OutlinedTextField(
                        value = veiculoSelecionado?.placa ?: "Selecione um veículo",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        veiculosDisponiveis.forEach { veiculo ->
                            DropdownMenuItem(
                                text = { Text("${veiculo.placa} - ${veiculo.modelo}") },
                                onClick = {
                                    veiculoSelecionado = veiculo
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { veiculoSelecionado?.let { onConfirm(it) } },
                enabled = veiculoSelecionado != null
            ) {
                Text("Confirmar")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}
