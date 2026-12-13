package io.github.lordidra.pyrotechnically

import net.kyori.adventure.text.Component
import org.bukkit.Material

object Util {
    fun colorFromConcreteMaterial(material: Material): Component {
        val key = when (material) {
            Material.WHITE_CONCRETE -> "white"
            Material.LIGHT_GRAY_CONCRETE -> "light_gray"
            Material.GRAY_CONCRETE -> "gray"
            Material.BLACK_CONCRETE -> "black"
            Material.BROWN_CONCRETE -> "brown"
            Material.RED_CONCRETE -> "red"
            Material.ORANGE_CONCRETE -> "orange"
            Material.YELLOW_CONCRETE -> "yellow"
            Material.LIME_CONCRETE -> "lime"
            Material.GREEN_CONCRETE -> "green"
            Material.CYAN_CONCRETE -> "cyan"
            Material.LIGHT_BLUE_CONCRETE -> "light_blue"
            Material.BLUE_CONCRETE -> "blue"
            Material.PURPLE_CONCRETE -> "purple"
            Material.MAGENTA_CONCRETE -> "magenta"
            Material.PINK_CONCRETE -> "pink"
            else -> throw IllegalArgumentException("$material is not a concrete material")
        }
        return Component.translatable("pyrotechnically.color.$key")
    }
}