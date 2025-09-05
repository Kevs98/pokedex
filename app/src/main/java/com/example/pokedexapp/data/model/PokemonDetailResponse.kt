package com.example.pokedexapp.data.model

import com.google.gson.annotations.SerializedName

data class PokemonDetailResponse(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<Type>,
    val stats: List<Stat>
)

data class Type(
    val slot: Int,
    val type: Species
)

data class Species(
    val name: String,
    val url: String
)

data class Stat(
    @SerializedName("base_stat")
    val baseStat: Int,
    val stat: Species
)