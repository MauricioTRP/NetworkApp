package com.softserveacademy.networking.data

import com.softserveacademy.networking.domain.Pokemon
import kotlinx.serialization.Serializable

/**
 * Respuesta "plana" desde el API
 * Pero no es parte del dominio
 *
 * DTO: Data Transfer Object (Network)
 * DAO: Data Access Object (Local Databases)
 */
@Serializable
data class PokemonDTO(
    val name: String,
    val height: Int,
    val id: Int
)

fun PokemonDTO.toDomain(): Pokemon {
    return Pokemon(
        name = this.name,
        height =  this.height,
        id = this.id
    )
}