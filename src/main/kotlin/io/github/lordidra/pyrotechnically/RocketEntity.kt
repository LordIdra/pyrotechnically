package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.Rebar
import io.github.pylonmc.rebar.entity.display.ItemDisplayBuilder
import io.github.pylonmc.rebar.entity.display.transform.TransformBuilder
import io.github.pylonmc.rebar.util.delayTicks
import kotlinx.coroutines.launch
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.util.Vector
import org.joml.Vector3f

class RocketEntity(val location: Location) {

    var age = 0
    val duration = 10
    val fuse = 15
    val lifetime = duration + fuse

    val display = ItemDisplayBuilder()
        .material(Material.GRAY_CONCRETE)
        .transformation(TransformBuilder()
            .rotate(0.0, Math.PI / 4, 0.0)
            .scale(0.1, 0.4, 0.1)
        )
        .build(location.clone().add(0.0, 0.2, 0.0))

    var velocity = Vector3f(0.0F, 0.5F, 0.0F)
    var position = Vector3f()

    init {
        Rebar.scope.launch(Rebar.mainThreadDispatcher) {
            try {
                while (age < lifetime) {
                    tick()
                    delayTicks(TICK_INTERVAL.toLong())
                }
                explode()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                display.remove()
            }
        }
    }

    private fun tick() {
        age += TICK_INTERVAL

        // Integrate
        position.add(Vector3f(velocity).mul(TICK_INTERVAL.toFloat()))
        if (age > duration) {
            velocity.y -= 0.02F * TICK_INTERVAL
        }

        // Update transformation
        display.interpolationDelay = 0
        display.interpolationDuration = TICK_INTERVAL
        display.setTransformationMatrix(TransformBuilder()
            .translate(position)
            .rotate(0.0, Math.PI / 4, 0.0)
            .scale(0.1, 0.4, 0.1)
            .buildForItemDisplay()
        )
    }

    private fun explode() {
        StarSegment(Material.RED_CONCRETE, 1, StarSize.MEDIUM, StarTrail(Material.ORANGE_CONCRETE, 25))
            .detonate(location.clone().add(Vector.fromJOML(position)))
    }

    companion object {
        private const val TICK_INTERVAL = 2
    }
}
