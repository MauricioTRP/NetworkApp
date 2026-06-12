package com.softserveacademy.networking

import android.app.Application
import com.softserveacademy.networking.data.PokemonRepoImpl
import com.softserveacademy.networking.domain.GetPokemonByNameUseCase
import com.softserveacademy.networking.domain.PokemonRepo

class NetworkingApp : Application() {
    lateinit var pokemonRepo: PokemonRepo
    lateinit var getPokemonByNameUseCase: GetPokemonByNameUseCase

    override fun onCreate() {
        super.onCreate()

        pokemonRepo = PokemonRepoImpl()
        getPokemonByNameUseCase = GetPokemonByNameUseCase(pokemonRepo)
    }
}
