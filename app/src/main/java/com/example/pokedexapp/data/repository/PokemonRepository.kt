package com.example.pokedexapp.data.repository

import com.example.pokedexapp.data.model.PokemonDetailResponse
import com.example.pokedexapp.data.model.PokemonListResponse
import com.example.pokedexapp.data.model.PokemonSpeciesResponse
import com.example.pokedexapp.data.remote.PokeApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PokemonRepository @Inject constructor(private val api: PokeApi) {
    suspend fun getPokemonList(limit: Int, offset: Int): PokemonListResponse {
        return api.getPokemonList(offset, limit)
    }

    suspend fun getPokemonDetails(pokemonId: Int): PokemonDetailResponse {
        return api.getPokemonDetails(pokemonId)
    }

    suspend fun getPokemonSpecies(pokemonId: Int): PokemonSpeciesResponse {
        return api.getPokemonSpecies(pokemonId)
    }
}