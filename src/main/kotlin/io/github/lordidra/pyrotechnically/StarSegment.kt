package io.github.lordidra.pyrotechnically

import org.bukkit.Location
import org.bukkit.Material
import org.joml.Vector3f
import java.util.Random

class StarSegment(
    val material: Material,
    val dyeCount: Int,
    val size: StarSize,
    val trail: StarTrail?,
) {

    fun detonate(location: Location) {
        for (i in 0..size.count) {
            val velocityMagnitude = size.initialVelocity * RANDOM.nextFloat(
                1.0F - INITIAL_VELOCITY_DELTA,
                1.0F + INITIAL_VELOCITY_DELTA
            )
            val velocity = randomVector().normalize().mul(velocityMagnitude)
            val rotation = randomPositiveVector().mul(2.0F * Math.PI.toFloat())
            val angularVelocity = randomPositiveVector().normalize().mul(INITIAL_ANGULAR_VELOCITY)
            val lifetime = RANDOM.nextInt(size.minLifetime, size.maxLifetime)
            val builder = ConfettiBuilder(location, velocity, material, lifetime)
                .scale(size.scale + dyeCount * size.scalePerAdditionalDye)
                .gravity(0.004F)
                .damping(0.07F)
                .rotation(rotation)
                .angularVelocity(angularVelocity)
                .fadeOutDuration(size.fadeOutDuration)
                .shrinkOutDuration(size.fadeOutDuration)
            ConfettiParticle(builder) { particle ->
                if (trail != null && RANDOM.nextInt(0, 2) == 0) {
                    val rotation = randomPositiveVector().mul(2.0F * Math.PI.toFloat())
                    val angularVelocity = randomPositiveVector().normalize().mul(INITIAL_ANGULAR_VELOCITY)
                    val trailBuilder = ConfettiBuilder(particle.location, Vector3f(), trail.material, trail.lifetime)
                        .scale(0.07F)
                        .gravity(0.002F)
                        .damping(0.2F)
                        .rotation(rotation)
                        .angularVelocity(angularVelocity)
                        .fadeOutDuration(trail.lifetime)
                        .shrinkOutDuration(trail.lifetime)
                    ConfettiParticle(trailBuilder)
                }
            }
        }
    }

    companion object {
        val RANDOM = Random()

        const val INITIAL_ANGULAR_VELOCITY = 0.3F
        const val INITIAL_VELOCITY_DELTA = 0.1F

        fun randomPositiveVector(): Vector3f = Vector3f(
            RANDOM.nextFloat(),
            RANDOM.nextFloat(),
            RANDOM.nextFloat()
        )

        fun randomVector(): Vector3f = randomPositiveVector().sub(0.5F, 0.5F, 0.5F)
    }
}