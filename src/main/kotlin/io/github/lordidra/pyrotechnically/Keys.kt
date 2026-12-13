package io.github.lordidra.pyrotechnically

import org.bukkit.NamespacedKey

object Keys {

    fun key(x: String) = NamespacedKey(Pyrotechnically.instance, x)

    val ROCKET = key("rocket")
    val SEGMENT_TABLE = key("segment_table")
    val SEGMENT_TABLE_NODE_SELECTOR = key("segment_table_node_selector")
    val SEGMENT_TABLE_TOP = key("segment_table_top")
    val PROPULSION_SEGMENT = key("propulsion_segment")
}