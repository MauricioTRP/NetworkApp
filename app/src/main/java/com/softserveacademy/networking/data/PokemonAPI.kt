package com.softserveacademy.networking.data

import com.softserveacademy.networking.domain.Pokemon
import retrofit2.http.GET
import retrofit2.http.Path

interface PokemonAPI {
    // GET -> Obtiene información
    @GET("api/v2/pokemon")
    suspend fun getPokemons() : List<Pokemon>

    @GET("api/v2/pokemon/{name}")
    suspend fun getPokemonByName(
        @Path("name") name: String
    ) : Pokemon
}