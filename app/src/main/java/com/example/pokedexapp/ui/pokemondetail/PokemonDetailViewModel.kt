package com.example.pokedexapp.ui.pokemondetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedexapp.data.model.PokemonDetailResponse
import com.example.pokedexapp.data.model.PokemonSpeciesResponse
import com.example.pokedexapp.data.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonDetailViewModel @Inject constructor(
    private val repository: PokemonRepository
): ViewModel() {
    private val _pokemonDetails = MutableStateFlow<PokemonDetailResponse?>(null)
    val pokemonDetails: StateFlow<PokemonDetailResponse?> = _pokemonDetails

    private val _pokemonSpecies = MutableStateFlow<PokemonSpeciesResponse?>(null)
    val pokemonSpecies: StateFlow<PokemonSpeciesResponse?> = _pokemonSpecies

    fun LookPokemonDetails(pokemonId: Int) {
        viewModelScope.launch {
            try {
                _pokemonDetails.value = repository.getPokemonDetails(pokemonId)
            } catch (e: Exception){

            }
        }
    }

    fun getPokemonDescriptionInSpanish(): String {
        return _pokemonSpecies.value?.flavorTextEntries
            ?.firstOrNull { it.language.name == "es" }
            ?.flavorText
            ?.replace("\n", " ")  // Usa solo "\n"
            ?: "No se encontró descripción en español."
    }
}