package com.softserveacademy.networking.domain

interface PokemonRepo {
    suspend fun getPokemon(): Pokemon
}
