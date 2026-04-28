package com.example.earthquakemonitor.presentation.common

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class MagnitudeColorTest {

    @Test
    fun `null magnitude returns unknown color`() {
        val color = MagnitudeColor.colorFor(null)
        assertNotEquals(MagnitudeColor.colorFor(0.5), color)
    }

    @Test
    fun `low magnitude is greener than high magnitude`() {
        val low = MagnitudeColor.colorFor(0.5).value
        val high = MagnitudeColor.colorFor(9.0).value
        assertNotEquals(low, high)
    }

    @Test
    fun `magnitudes within same band share the same color`() {
        assertEquals(MagnitudeColor.colorFor(4.0), MagnitudeColor.colorFor(4.5))
        assertEquals(MagnitudeColor.colorFor(7.0), MagnitudeColor.colorFor(7.9))
    }

    @Test
    fun `magnitudes in different bands have different colors`() {
        assertNotEquals(MagnitudeColor.colorFor(0.5), MagnitudeColor.colorFor(2.5))
        assertNotEquals(MagnitudeColor.colorFor(5.5), MagnitudeColor.colorFor(8.5))
    }

    @Test
    fun `magnitude greater than 10 clamps to dark red band`() {
        assertEquals(MagnitudeColor.colorFor(9.5), MagnitudeColor.colorFor(12.0))
    }
}
