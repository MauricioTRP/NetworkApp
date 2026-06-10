package com.softserveacademy.networking.presentation

import com.softserveacademy.networking.domain.Pokemon

data class UIState(
    val isLoading: Boolean = false,
    val pokemon: Pokemon? = null,
    val error: String? = null
)
