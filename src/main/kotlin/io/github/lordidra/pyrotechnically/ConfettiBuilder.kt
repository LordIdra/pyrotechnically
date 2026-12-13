package io.github.lordidra.pyrotechnically

import org.bukkit.Location
import org.bukkit.Material
import org.joml.Vector3f

class ConfettiBuilder(
    val location: Location,
    val velocity: Vector3f,
    val material: Material,
    val lifetime: Int
) {
    var brightness: Int = 15
    var scale: Float = 0.1F
    var gravity: Float = 0.0F
    var damping: Float = 0.0F
    var verticalDamping: Float = 0.0F
    var rotation: Vector3f = Vector3f()
    var angularVelocity: Vector3f = Vector3f()
    var angularDamping: Float = 0.0F
    var shrinkOutDuration: Int = 0
    var fadeOutDuration: Int = 0

    fun brightness(brightness: Int) = apply { this.brightness = brightness }
    fun scale(scale: Float) = apply { this.scale = scale }
    fun gravity(gravity: Float) = apply { this.gravity = gravity }
    fun damping(damping: Float) = apply { this.damping = damping }
    fun rotation(rotation: Vector3f) = apply { this.rotation = rotation }
    fun angularVelocity(angularVelocity: Vector3f) = apply { this.angularVelocity = angularVelocity }
    fun angularResistance(angularResistance: Float) = apply { this.angularDamping = angularResistance }
    fun shrinkOutDuration(shrinkOutDuration: Int) = apply { this.shrinkOutDuration = shrinkOutDuration }
    fun fadeOutDuration(fadeOutDuration: Int) = apply { this.fadeOutDuration = fadeOutDuration }
}