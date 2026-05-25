package com.example.practica10.ui.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practica10.data.model.Pokemon
import com.example.practica10.data.repository.PokemonRepository
import kotlinx.coroutines.launch

class PokemonViewModel(private val repository: PokemonRepository = PokemonRepository()) : ViewModel() {
    private val _pokemons = mutableStateOf<List<Pokemon>>(emptyList())
    val pokemons: State<List<Pokemon>> = _pokemons
    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading
    init {
        fetchPokemons()
    }
    fun fetchPokemons() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getPokemons()
                if (response.isSuccessful) {
                    _pokemons.value = response.body() ?: emptyList()
                }
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun addPokemon(name: String, type: String, imageUrl: String) {
        viewModelScope.launch {
            val newPokemon = Pokemon(name = name, type = type, imageUrl = imageUrl)
            try {
                val response = repository.createPokemon(newPokemon)
                if (response.isSuccessful) {
                    fetchPokemons()
                }
            } catch (e: Exception) { /* Handle error */ }
        }
    }
    fun updatePokemon(id: String, name: String, type: String, imageUrl: String) {
        viewModelScope.launch {
            val updatedPokemon = Pokemon(id = id, name = name, type = type, imageUrl = imageUrl)
            try {
                val response = repository.updatePokemon(id, updatedPokemon)
                if (response.isSuccessful) {
                    fetchPokemons()
                }
            } catch (e: Exception) { /* Handle error */ }
        }
    }

    fun deletePokemon(id: String) {
        viewModelScope.launch {
            try {
                val response = repository.deletePokemon(id)
                if (response.isSuccessful) {
                    fetchPokemons()
                }
            } catch (e: Exception) { /* Handle error */ }
        }
    }
}
