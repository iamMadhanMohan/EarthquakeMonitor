package com.example.earthquakemonitor.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface AppRoutes {

    @Serializable
    data object Summary : AppRoutes

    @Serializable
    data class Detail(
        val id: String,
        val title: String,
    ) : AppRoutes
}
