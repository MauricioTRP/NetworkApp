package com.softserveacademy.networking.data

import android.util.Log
import com.softserveacademy.networking.domain.Pokemon
import com.softserveacademy.networking.domain.PokemonRepo

class PokemonRepoImpl : PokemonRepo {
    // network
    val pokemonApi = RetrofitClient.api

    override suspend fun getPokemonByName(name: String): Pokemon {
        // Hacemos Llamado de Red
        // Convertimos el resultado de capa data a domain
        val pokemonResult = pokemonApi.getPokemonByName(name)
        pokemonResult.fold(
            onSuccess = { pokemonDTO ->
                return pokemonDTO.toDomain()
            },
            onFailure = { error ->
                Log.e("Network PokemonError:", error.message ?: "Unknown Error")
                throw error
            }
        )
    }
}