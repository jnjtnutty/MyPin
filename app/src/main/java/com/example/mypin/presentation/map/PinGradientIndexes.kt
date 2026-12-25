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
