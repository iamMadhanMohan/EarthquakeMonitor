package com.example.earthquakemonitor.data.mapper

import com.example.earthquakemonitor.data.remote.dto.FeatureCollectionDto
import com.example.earthquakemonitor.data.remote.dto.FeatureDto
import com.example.earthquakemonitor.data.remote.dto.GeometryDto
import com.example.earthquakemonitor.data.remote.dto.MetadataDto
import com.example.earthquakemonitor.data.remote.dto.PropertiesDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class EarthquakeMapperTest {

    @Test
    fun `toFeed maps title and well-formed features`() {
        val dto = FeatureCollectionDto(
            metadata = MetadataDto(title = "Past Hour", generated = 100L, count = 1),
            features = listOf(
                FeatureDto(
                    id = "abc",
                    properties = PropertiesDto(
                        mag = 4.5,
                        place = "10km E of Somewhere",
                        time = 1_700_000_000_000L,
                        title = "M 4.5 - Somewhere",
                    ),
                    geometry = GeometryDto(coordinates = listOf(-118.0, 34.0, 10.5)),
                ),
            ),
        )

        val feed = EarthquakeMapper.toFeed(dto)

        assertEquals("Past Hour", feed.title)
        assertEquals(1, feed.earthquakes.size)
        val first = feed.earthquakes.first()
        assertEquals("abc", first.id)
        assertEquals(4.5, first.magnitude!!, 0.0001)
        assertEquals(-118.0, first.longitude, 0.0001)
        assertEquals(34.0, first.latitude, 0.0001)
        assertEquals(10.5, first.depthKm, 0.0001)
    }

    @Test
    fun `toFeed drops feature with malformed coordinates`() {
        val dto = FeatureCollectionDto(
            features = listOf(
                FeatureDto(
                    id = "abc",
                    properties = PropertiesDto(),
                    geometry = GeometryDto(coordinates = listOf(1.0, 2.0)), // missing depth
                ),
            ),
        )
        assertTrue(EarthquakeMapper.toFeed(dto).earthquakes.isEmpty())
    }

    @Test
    fun `toFeed drops feature with missing id`() {
        val dto = FeatureCollectionDto(
            features = listOf(
                FeatureDto(
                    id = null,
                    properties = PropertiesDto(),
                    geometry = GeometryDto(coordinates = listOf(1.0, 2.0, 3.0)),
                ),
            ),
        )
        assertTrue(EarthquakeMapper.toFeed(dto).earthquakes.isEmpty())
    }

    @Test
    fun `toDetail returns null when id missing`() {
        val dto = FeatureDto(
            id = null,
            geometry = GeometryDto(coordinates = listOf(1.0, 2.0, 3.0)),
        )
        assertNull(EarthquakeMapper.toDetail(dto))
    }

    @Test
    fun `toDetail maps fields correctly`() {
        val dto = FeatureDto(
            id = "id1",
            properties = PropertiesDto(mag = 6.2, place = "Place", time = 42L, title = "M 6.2 - Place"),
            geometry = GeometryDto(coordinates = listOf(-100.0, 40.0, 25.0)),
        )
        val detail = EarthquakeMapper.toDetail(dto)
        assertNotNull(detail)
        assertEquals("id1", detail!!.id)
        assertEquals(6.2, detail.magnitude!!, 0.0001)
        assertEquals(40.0, detail.latitude, 0.0001)
        assertEquals(-100.0, detail.longitude, 0.0001)
        assertEquals(25.0, detail.depthKm, 0.0001)
    }
}
