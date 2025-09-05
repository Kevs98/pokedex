package com.example.pokedexapp.ui.pokemonlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedexapp.data.model.Pokemon
import com.example.pokedexapp.data.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(private val repository: PokemonRepository): ViewModel(){
    private val _pokemonList = MutableStateFlow<List<Pokemon>>(emptyList())
    val pokemonList: StateFlow<List<Pokemon>> = _pokemonList

    val _search = MutableStateFlow("")
    val search: StateFlow<String> = _search.asStateFlow()

    val filteredPokemonList: StateFlow<List<Pokemon>> = combine(
        _pokemonList,
        _search
    ) { pokemons, search ->
        if (search.isBlank()) {
            pokemons
        } else {
            pokemons.filter {
                val byName = it.name.contains(search, ignoreCase = true)
                val byNumber = try {
                    it.getPokemonId() == search.toInt()
                } catch (e: NumberFormatException) {
                    false
                }

                byName || byNumber
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        loadPokemonList()
    }

    fun loadPokemonList() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val response = repository.getPokemonList(limit = 151, offset = 0)
                _pokemonList.value = response.results
            } catch (e: Exception) {
                _error.value = "Error loading pokemons: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun onSearchPokemonChange(text: String){
        _search.value = text
    }
}