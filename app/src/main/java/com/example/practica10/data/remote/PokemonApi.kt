package com.example.practica10.data.remote

import com.example.practica10.data.model.Pokemon
import retrofit2.Response
import retrofit2.http.*

interface PokemonApi {
    @GET("pokemon")
    suspend fun getPokemons(): Response<List<Pokemon>>
    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") id: String): Response<Pokemon>
    @POST("pokemon")
    suspend fun createPokemon(@Body pokemon: Pokemon): Response<Pokemon>
    @PUT("pokemon/{id}")
    suspend fun updatePokemon(@Path("id") id: String, @Body pokemon: Pokemon): Response<Pokemon>
    @DELETE("pokemon/{id}")
    suspend fun deletePokemon(@Path("id") id: String): Response<Pokemon>
}