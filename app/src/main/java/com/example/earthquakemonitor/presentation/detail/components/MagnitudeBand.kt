package com.example.earthquakemonitor.presentation.detail.components

internal fun magnitudeBand(mag: Double?): String {
    if (mag == null) return "Unknown"
    return when (mag.coerceIn(0.0, 9.99)) {
        in 0.0..2.99 -> "Minor"
        in 3.0..3.99 -> "Light"
        in 4.0..4.99 -> "Moderate"
        in 5.0..5.99 -> "Strong"
        in 6.0..6.99 -> "Very strong"
        in 7.0..7.99 -> "Major"
        in 8.0..8.99 -> "Great"
        else -> "Catastrophic"
    }
}
