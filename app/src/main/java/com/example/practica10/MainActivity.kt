package com.example.practica10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practica10.ui.screens.PokemonScreen
import com.example.practica10.ui.theme.Practica10Theme
import com.example.practica10.ui.viewmodel.PokemonViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica10Theme {
                val pokemonViewModel: PokemonViewModel = viewModel()
                PokemonScreen(viewModel = pokemonViewModel)
            }
        }
    }
}
