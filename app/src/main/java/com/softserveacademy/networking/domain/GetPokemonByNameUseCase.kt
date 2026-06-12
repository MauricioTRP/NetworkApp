package com.softserveacademy.networking.domain

class GetPokemonByNameUseCase(
    private val pokemonRepo: PokemonRepo
) {
    suspend operator fun invoke(name: String) : Pokemon {
        return pokemonRepo.getPokemonByName(name.trim())
    }
}