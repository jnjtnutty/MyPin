package com.example.mypin.presentation.map

import com.example.mypin.domain.model.PinEntity

/**
 * Gives every place a gradient by its position in the full list of [pins].
 *
 * Build this from all places, not the filtered ones, so that a pin and its row
 * keep the same colour under every filter.
 */
internal fun gradientIndexesOf(pins: List<PinEntity>, gradientCount: Int): Map<String, Int> =
    pins.withIndex().associate { (index, pin) -> pin.id to index % gradientCount }

/**
 * The first character of [name], or nothing if it is empty.
 *
 * Takes a whole code point: half an emoji is invalid text, which MapLibre's
 * native code can't convert when it is part of an icon name.
 */
internal fun initialOf(name: String): String =
    if (name.isEmpty()) "" else name.substring(0, name.offsetByCodePoints(0, 1))
