package com.softserveacademy.networking.data

import com.softserveacademy.networking.domain.Pokemon
import com.softserveacademy.networking.domain.PokemonRepo

class PokemonRepoImpl : PokemonRepo {
    // network

    override suspend fun getPokemon(): Pokemon {
        TODO("Not yet implemented")
    }
}