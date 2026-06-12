package com.softserveacademy.networking.presentation

import com.softserveacademy.networking.domain.Pokemon

sealed class UIState(
    val isLoading: Boolean = false,
    val pokemon: Pokemon? = null,
    val error: String? = null
)

sealed class UIStateSealed() {
    data class Error(val msg: String?) : UIStateSealed()
    data class Data(val pokemon: Pokemon?) : UIStateSealed()
    data class isLoading(val state: Boolean = false) : UIStateSealed()
}
