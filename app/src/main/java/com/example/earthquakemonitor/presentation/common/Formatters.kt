package com.example.earthquakemonitor.presentation.common

import java.text.DateFormat
import java.util.Date
import java.util.Locale

object Formatters {

    fun formatDateTime(epochMillis: Long): String {
        if (epochMillis <= 0L) return "—"
        val df = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, Locale.getDefault())
        return df.format(Date(epochMillis))
    }

    fun formatRelative(epochMillis: Long, nowMillis: Long = System.currentTimeMillis()): String {
        if (epochMillis <= 0L) return ""
        val diff = (nowMillis - epochMillis).coerceAtLeast(0L)
        val minutes = diff / 60_000L
        return when {
            minutes < 1L -> "just now"
            minutes < 60L -> "${minutes}m ago"
            else -> "${minutes / 60L}h ago"
        }
    }

    fun formatMagnitude(magnitude: Double?): String =
        magnitude?.let { String.format(Locale.US, "%.1f", it) } ?: "—"

    fun formatDepth(depthKm: Double): String =
        String.format(Locale.US, "%.1f km", depthKm)

    fun formatLatLng(latitude: Double, longitude: Double): String =
        String.format(Locale.US, "%.4f, %.4f", latitude, longitude)
}
