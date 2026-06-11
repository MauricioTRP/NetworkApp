package com.softserveacademy.networking.data

import android.util.Log
import com.softserveacademy.networking.domain.Pokemon
import com.softserveacademy.networking.domain.PokemonRepo
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PokemonRepoImpl(
    val ioDispatcher : CoroutineDispatcher = Dispatchers.IO
) : PokemonRepo {
    // network
    val pokemonApi = RetrofitClient.api

    override suspend fun getPokemonByName(name: String): Pokemon {
        // Hacemos Llamado de Red
        // Convertimos el resultado de capa data a domain

        return withContext(ioDispatcher) {

            val result = runCatching {
                pokemonApi.getPokemonByName(name)
            }

            val dto = result.getOrElse { error ->
                Log.e("PokemonRepo", error.message ?: "Unknown Error")
                throw error
            }

            dto.toDomain()
        }
    }
}