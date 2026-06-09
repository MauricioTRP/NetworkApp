package com.softserveacademy.networking.data

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://pokeapi.co/"

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    val api: PokemonAPI by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL) // URL del API
            .client(client)     // Cliente que hace llamados de red
            .addConverterFactory(GsonConverterFactory.create()) // Serialización
            .build()    // Construye objeto "genérico"
            .create(PokemonAPI::class.java) // nombre de interfaz con endpoints
    }
}