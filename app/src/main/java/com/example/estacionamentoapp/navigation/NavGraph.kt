package com.example.estacionamentoapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.estacionamentoapp.screens.motoristas.MotoristaScreen
import com.example.estacionamentoapp.screens.vagas.VagasScreen
import com.example.estacionamentoapp.screens.veiculos.VeiculoScreen
import com.example.estacionamentoapp.ui.EstacionamentoViewModelFactory
import com.example.estacionamentoapp.ui.viewmodel.MotoristaViewModel
import com.example.estacionamentoapp.ui.viewmodel.VagaViewModel
import com.example.estacionamentoapp.ui.viewmodel.VeiculoViewModel

@Composable
fun NavGraph(modifier: Modifier = Modifier) {

    val navController = rememberNavController()
    // Acessa o contexto local para criar a factory
    val context = LocalContext.current
    // Cria a factory que sabe como instanciar nossos ViewModels
    val factory = EstacionamentoViewModelFactory(context)

    NavHost(
        navController = navController,
        startDestination = "veiculos",
        modifier = modifier
    ) {

        // Tela principal - Veículos
        composable("veiculos") {
            // Cria (ou obtém) os ViewModels necessários para esta tela
            val veiculoViewModel: VeiculoViewModel = viewModel(factory = factory)
            val motoristaViewModel: MotoristaViewModel = viewModel(factory = factory)
            VeiculoScreen(
                // Os nomes dos parâmetros serão ajustados na própria tela no próximo passo.
                veiculoViewModel = veiculoViewModel,
                motoristaViewModel = motoristaViewModel,
                onNavigateToVagas = { navController.navigate("vagas") },
                onNavigateToMotoristas = { navController.navigate("motoristas") }
            )
        }

        // Tela de Vagas
        composable("vagas") {
            val vagaViewModel: VagaViewModel = viewModel(factory = factory)
            val veiculoViewModel: VeiculoViewModel = viewModel(factory = factory)
            VagasScreen(
                // Os nomes dos parâmetros serão ajustados na própria tela no próximo passo.
                vagaViewModel = vagaViewModel,
                veiculoViewModel = veiculoViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        // Tela de Motoristas
        composable("motoristas") {
            val motoristaViewModel: MotoristaViewModel = viewModel(factory = factory)
            MotoristaScreen(
                // O nome do parâmetro será ajustado na própria tela no próximo passo.
                viewModel = motoristaViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
