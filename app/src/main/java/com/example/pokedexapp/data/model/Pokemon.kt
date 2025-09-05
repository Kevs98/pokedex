package com.example.pokedexapp.data.model

class Pokemon(val name: String, val url: String) {
    fun getPokemonId(): Int {
        return url.substringAfter("pokemon/").replace("/", "").toInt()
    }

    fun getImageUrl(): String {
        val pokemonId = getPokemonId()
        return "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$pokemonId.png"
    }
}