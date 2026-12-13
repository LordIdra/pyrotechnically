package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.util.gui.unit.UnitFormat
import net.kyori.adventure.text.format.Style
import net.kyori.adventure.text.format.TextColor

object Units {
    val NEWTONS = UnitFormat(
        Pyrotechnically.instance,
        "newtons",
        defaultStyle = Style.style(TextColor.color(0xa1cc9d))
    )
}