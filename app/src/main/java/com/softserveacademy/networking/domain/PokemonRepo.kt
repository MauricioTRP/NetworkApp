package com.softserveacademy.networking.domain

interface PokemonRepo {
    suspend fun getPokemonByName(name: String): Pokemon
}
