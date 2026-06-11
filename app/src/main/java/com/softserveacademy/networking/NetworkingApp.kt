package com.softserveacademy.networking

import android.app.Application
import com.softserveacademy.networking.data.PokemonRepoImpl
import com.softserveacademy.networking.domain.PokemonRepo

class NetworkingApp : Application() {
    lateinit var pokemonRepo: PokemonRepo

    override fun onCreate() {
        super.onCreate()

        pokemonRepo = PokemonRepoImpl()
    }
}
