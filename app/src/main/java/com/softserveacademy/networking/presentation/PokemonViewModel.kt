package com.softserveacademy.networking.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.softserveacademy.networking.NetworkingApp
import com.softserveacademy.networking.domain.GetPokemonByNameUseCase
import com.softserveacademy.networking.domain.PokemonRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PokemonViewModel(
    private val getPokemonByNameUseCase: GetPokemonByNameUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(UIStateSealed.isLoading() as UIStateSealed)
    val uiState = _uiState.asStateFlow()

    fun loadPikachu() {
        viewModelScope.launch {
            // indicar que está cargando
            _uiState.update {
                UIStateSealed.isLoading(true)
            }
            try {
                // Poblar el pokemon en el _uiState
                val pokemon = getPokemonByNameUseCase("Ditto")

                _uiState.update {
                    UIStateSealed.Data(pokemon)
                }
            } catch (e: Exception) {
                // Poblar error en _uiState
                _uiState.update {
                    UIStateSealed.Error(e.message)
                }
            } finally {
                // Indicar que ya no está cargando
//                _uiState.update {
//                    it.copy(isLoading = false)
//                }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as NetworkingApp)
                val useCase = application.getPokemonByNameUseCase

                PokemonViewModel(
                    getPokemonByNameUseCase = useCase
                )
            }
        }
    }
}