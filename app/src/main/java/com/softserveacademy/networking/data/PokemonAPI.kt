package com.softserveacademy.networking.data

import retrofit2.http.GET
import retrofit2.http.Path

interface PokemonAPI {
    // GET -> Obtiene información
    @GET("api/v2/pokemon")
    suspend fun getPokemons() : Result<List<PokemonDTO>>

    @GET("api/v2/pokemon/{name}")
    suspend fun getPokemonByName(
        @Path("name") name: String
    ) : Result<PokemonDTO>
}