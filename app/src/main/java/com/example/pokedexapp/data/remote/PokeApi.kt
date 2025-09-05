package com.example.pokedexapp.data.remote

import com.example.pokedexapp.data.model.PokemonDetailResponse
import com.example.pokedexapp.data.model.PokemonListResponse
import com.example.pokedexapp.data.model.PokemonSpeciesResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokeApi {
    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int
    ): PokemonListResponse

    @GET("pokemon/{id}")
    suspend fun getPokemonDetails(
        @Path("id") pokemonId: Int
    ): PokemonDetailResponse

    @GET("pokemon-species/{id}")
    suspend fun getPokemonSpecies(
        @Path("id") pokemonId: Int
    ): PokemonSpeciesResponse
}