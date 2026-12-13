package io.github.lordidra.pyrotechnically

sealed interface SegmentModifier {
    class FuelModifier(val burnTime: Float) : SegmentModifier
}