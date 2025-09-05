package com.example.pokedexapp.ui.theme

import androidx.compose.ui.graphics.Color

enum class PokemonType {
    NORMAL, FIRE, WATER, GRASS, ELECTRIC, ICE, FIGHTING, POISON, GROUND, FLYING, PSYCHIC, BUG, ROCK, GHOST, DRAGON, STEEL, DARK, FAIRY
}

object TypeColors {
    fun getPokemonColor(type: PokemonType): Color {
        return when (type) {
            PokemonType.NORMAL -> Color(0xFFA8A878)
            PokemonType.FIRE -> Color(0xFFF08030)
            PokemonType.WATER -> Color(0xFF6890F0)
            PokemonType.GRASS -> Color(0xFF78C850)
            PokemonType.ELECTRIC -> Color(0xFFF8D030)
            PokemonType.ICE -> Color(0xFF98D8D8)
            PokemonType.FIGHTING -> Color(0xFFC03028)
            PokemonType.POISON -> Color(0xFFA040A0)
            PokemonType.GROUND -> Color(0xFFE0C068)
            PokemonType.FLYING -> Color(0xFFA890F0)
            PokemonType.PSYCHIC -> Color(0xFFF85888)
            PokemonType.BUG -> Color(0xFFA8B820)
            PokemonType.ROCK -> Color(0xFFB8A038)
            PokemonType.GHOST -> Color(0xFF705898)
            PokemonType.DRAGON -> Color(0xFF7038F8)
            PokemonType.STEEL -> Color(0xFFB8B8D0)
            PokemonType.DARK -> Color(0xFF705848)
            PokemonType.FAIRY -> Color(0xFFEE99AC)
            else -> Color.White
        }
    }
}