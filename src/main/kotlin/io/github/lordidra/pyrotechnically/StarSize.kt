package io.github.lordidra.pyrotechnically

enum class StarSize(
    val count: Int,
    val scale: Float,
    val scalePerAdditionalDye: Float,
    val initialVelocity: Float,
    val minLifetime: Int,
    val maxLifetime: Int,
    val fadeOutDuration: Int
) {
    //TINY(16, 0.06F, 0.02F, 0.1F, 15, 30, 20),
    //SMALL(16, 0.07F, 0.025F, 0.15F, 20, 40, 20),
    MEDIUM(16, 0.08F, 0.03F, 0.2F, 25, 45, 20),
    //LARGE(16, 0.12F, 0.035F, 0.25F, 30, 50, 20);
}