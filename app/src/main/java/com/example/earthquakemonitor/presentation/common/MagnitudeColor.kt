package com.example.earthquakemonitor.presentation.common

import androidx.compose.ui.graphics.Color

object MagnitudeColor {

    private val GREEN = Color(0xFF2E7D32)
    private val LIGHT_GREEN = Color(0xFF66BB6A)
    private val LIME = Color(0xFFAEEA00)
    private val YELLOW = Color(0xFFFFEB3B)
    private val AMBER = Color(0xFFFFC107)
    private val ORANGE = Color(0xFFFF9800)
    private val DEEP_ORANGE = Color(0xFFFF5722)
    private val RED = Color(0xFFE53935)
    private val CRIMSON = Color(0xFFB71C1C)
    private val DARK_RED = Color(0xFF7F0000)
    private val UNKNOWN = Color(0xFF9E9E9E)

    fun colorFor(magnitude: Double?): Color {
        if (magnitude == null) return UNKNOWN
        return when (magnitude.coerceIn(0.0, 9.99)) {
            in 0.0..0.99 -> GREEN
            in 1.0..1.99 -> LIGHT_GREEN
            in 2.0..2.99 -> LIME
            in 3.0..3.99 -> YELLOW
            in 4.0..4.99 -> AMBER
            in 5.0..5.99 -> ORANGE
            in 6.0..6.99 -> DEEP_ORANGE
            in 7.0..7.99 -> RED
            in 8.0..8.99 -> CRIMSON
            else -> DARK_RED
        }
    }

    fun onColorFor(magnitude: Double?): Color {
        if (magnitude == null) return Color.White
        return if (magnitude < 3.0 || (magnitude in 3.0..4.99)) Color(0xFF1B1B1B) else Color.White
    }
}
