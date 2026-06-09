package com.softserveacademy.networking.data

import com.softserveacademy.networking.domain.Pokemon
import kotlinx.serialization.Serializable

/**
 * Respuesta "plana" desde el API
 * Pero no es parte del dominio
 */
@Serializable
data class PokemonDao(
    val name: String,
    val height: Int,
    val id: Int
)

fun PokemonDao.toDomain(): Pokemon {
    return Pokemon(
        name = this.name,
        height =  this.height,
        id = this.id
    )
}