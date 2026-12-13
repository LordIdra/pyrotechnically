package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.Rebar
import io.github.pylonmc.rebar.entity.display.ItemDisplayBuilder
import io.github.pylonmc.rebar.entity.display.transform.TransformBuilder
import io.github.pylonmc.rebar.util.delayTicks
import io.github.pylonmc.rebar.util.plusAssign
import io.github.pylonmc.rebar.util.times
import kotlinx.coroutines.launch
import org.bukkit.entity.Display
import org.bukkit.util.Transformation
import org.bukkit.util.Vector
import org.joml.Quaternionf
import org.joml.Vector3f
import java.util.Random
import java.util.function.Consumer
import kotlin.math.max

class ConfettiParticle(builder: ConfettiBuilder, val onTick: Consumer<ConfettiParticle>? = null) {
    val initialLocation = builder.location
    val lifetime = builder.lifetime
    val gravity = builder.gravity
    val damping = builder.damping
    val shrinkOutDuration = builder.shrinkOutDuration
    val fadeOutDuration = builder.fadeOutDuration
    val initialScale = builder.scale

    val display = ItemDisplayBuilder()
        .material(builder.material)
        .transformation(TransformBuilder()
            .scale(0.0)
        )
        .persistent(false)
        .build(builder.location)

    init {
        display.brightness = Display.Brightness(builder.brightness, builder.brightness)
    }

    var age = 0
    val position = Vector3f()
    val velocity = builder.velocity
    val rotation = builder.rotation
    val angularVelocity = builder.angularVelocity
    var scale = builder.scale
    var brightness = builder.brightness.toDouble()
    val location
        get() = initialLocation.clone().add(Vector.fromJOML(position))

    init {
        Rebar.scope.launch(Rebar.mainThreadDispatcher) {
            delayTicks(1) // Running on same tick as display created leads to interpolation not working
            try {
                while (age < lifetime) {
                    tick()
                    delayTicks(TICK_INTERVAL.toLong())
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                display.remove()
            }
        }
    }

    private fun tick() {
        age += TICK_INTERVAL

        // Shrink/fade
        if (shrinkOutDuration != 0 && lifetime - age <= shrinkOutDuration) {
            scale -= (initialScale / shrinkOutDuration) * TICK_INTERVAL
            scale = max(scale, 0.0F)
        }
        if (fadeOutDuration != 0 && lifetime - age <= fadeOutDuration) {
            brightness -= (15.0 / fadeOutDuration) * TICK_INTERVAL
            val intBrightness = Math.clamp(brightness.toLong(), 0, 15)
            display.brightness = Display.Brightness(intBrightness, intBrightness)
        }

        // Integrate
        val dx = (RANDOM.nextFloat() - 0.5F) * 0.001F * TICK_INTERVAL
        val dy = -gravity * TICK_INTERVAL
        val dz = (RANDOM.nextFloat() - 0.5F) * 0.001F * TICK_INTERVAL
        velocity.add(Vector3f(dx, dy, dz))
        velocity.x *= (1 - damping * TICK_INTERVAL)
        velocity.y *= (1 - damping * TICK_INTERVAL)
        velocity.z *= (1 - damping * TICK_INTERVAL)
        position += velocity * TICK_INTERVAL.toFloat()

        rotation += angularVelocity * TICK_INTERVAL.toFloat()

        // Update transformation
        val leftRotation = Quaternionf().rotationXYZ(rotation.x, rotation.y, rotation.z)
        display.interpolationDelay = 0
        display.interpolationDuration = TICK_INTERVAL
        display.transformation = Transformation(
            position,
            leftRotation,
            Vector3f(scale, scale, scale),
            display.transformation.rightRotation
        )

        // Custom ticking
        onTick?.accept(this)
    }

    companion object {
        const val TICK_INTERVAL = 2
        private val RANDOM = Random()
    }
}