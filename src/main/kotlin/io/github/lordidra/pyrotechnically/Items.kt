package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.item.RebarItem
import io.github.pylonmc.rebar.item.builder.ItemStackBuilder
import org.bukkit.Material

object Items {

    val segmentTable = ItemStackBuilder.rebar(Material.IRON_BLOCK, Keys.SEGMENT_TABLE)
        .build()

    val rocket = ItemStackBuilder.rebar(Material.FIREWORK_STAR, Keys.ROCKET)
        .build()

    val propulsionSegment = ItemStackBuilder.rebar(Material.LIGHT_GRAY_CONCRETE, Keys.PROPULSION_SEGMENT)
        .build()

    fun initialize() {
        RebarItem.register<RebarItem>(segmentTable)
            .withBlock(SegmentTable::class.java)
        RebarItem.register<Rocket>(rocket)
        RebarItem.register<PropulsionSegment>(propulsionSegment)
    }
}