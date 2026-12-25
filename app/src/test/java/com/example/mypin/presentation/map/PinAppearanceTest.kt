package com.example.mypin.presentation.map

import com.example.mypin.domain.model.PinEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class PinAppearanceTest {

    private fun pins(count: Int) = List(count) {
        PinEntity("place-$it", "Place $it", "Food", 37.78, -122.41, "", 4.5, 1.0)
    }

    @Test
    fun `no places give no indexes`() {
        assertEquals(emptyMap<String, Int>(), gradientIndexesOf(emptyList(), gradientCount = 8))
    }

    @Test
    fun `indexes start again when there are more places than gradients`() {
        val indexes = gradientIndexesOf(pins(4), gradientCount = 3)

        assertEquals(listOf(0, 1, 2, 0), pins(4).map { indexes.getValue(it.id) })
    }

    @Test
    fun `the initial is one whole character`() {
        assertEquals("S", initialOf("SFMOMA"))
        assertEquals("\uD83C\uDF5C", initialOf("\uD83C\uDF5C Ramen"))
        assertEquals("", initialOf(""))
    }
}
