package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.entity.RebarEntity
import org.bukkit.entity.ItemDisplay

object Entities {

    fun initialize() {
        RebarEntity.register<ItemDisplay, SegmentTableNodeSelector>(Keys.SEGMENT_TABLE_NODE_SELECTOR)
        RebarEntity.register<ItemDisplay, SegmentTableTop>(Keys.SEGMENT_TABLE_TOP)
    }
}