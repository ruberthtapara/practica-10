package com.example.practica10.data.repository

import com.example.practica10.data.model.Pokemon
import com.example.practica10.data.remote.PokemonApi
import com.example.practica10.data.remote.RetrofitClient

class PokemonRepository(private val api: PokemonApi = RetrofitClient.pokemonApi) {
    suspend fun getPokemons() = api.getPokemons()
    suspend fun getPokemon(id: String) = api.getPokemon(id)
    suspend fun createPokemon(pokemon: Pokemon) = api.createPokemon(pokemon)
    suspend fun updatePokemon(id: String, pokemon: Pokemon) = api.updatePokemon(id, pokemon)
    suspend fun deletePokemon(id: String) = api.deletePokemon(id)
}
