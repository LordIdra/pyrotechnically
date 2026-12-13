package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.datatypes.RebarSerializers
import io.github.pylonmc.rebar.i18n.RebarArgument
import io.github.pylonmc.rebar.item.RebarItem
import io.github.pylonmc.rebar.util.gui.unit.UnitFormat
import io.github.pylonmc.rebar.util.setNullable
import io.papermc.paper.persistence.PersistentDataKey
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

class PropulsionSegment(stack: ItemStack) : RebarItem(stack) {

    var thrust: Double
        get() = stack.persistentDataContainer.get(THRUST_KEY)!!
        set(value) { stack.editPersistentDataContainer { it.set(THRUST_KEY, value) } }

    var burnTime: Double
        get() = stack.persistentDataContainer.get(BURN_TIME_KEY)!!
        set(value) { stack.editPersistentDataContainer { it.set(BURN_TIME_KEY, value) } }

    var smokeModifier: PropulsionSmokeModifier?
        get() = stack.persistentDataContainer.get(SMOKE_MODIFIER_KEY)
        set(value) { stack.editPersistentDataContainer { it.setNullable(SMOKE_MODIFIER_KEY, value) } }

    var trail: Material?
        get() = stack.persistentDataContainer.get(TRAIL_KEY)
        set(value) { stack.editPersistentDataContainer { it.setNullable(TRAIL_KEY, value) } }

    companion object {
        val THRUST_KEY = PersistentDataKey.of(Keys.key("thrust"), RebarSerializers.DOUBLE)
        val BURN_TIME_KEY = PersistentDataKey.of(Keys.key("burn_time"), RebarSerializers.DOUBLE)
        val SMOKE_MODIFIER_KEY = PersistentDataKey.of(Keys.key("smoke_modifier"), RebarSerializers.ENUM.enumTypeFrom<PropulsionSmokeModifier>())
        val TRAIL_KEY = PersistentDataKey.of(Keys.key("trail_key"), RebarSerializers.MATERIAL)

        fun create(
            thrust: Double,
            burnTime: Double,
            smokeModifier: PropulsionSmokeModifier?,
            trail: Material?
        ): PropulsionSegment {
            val segment = PropulsionSegment(Items.propulsionSegment.clone())
            segment.thrust = thrust
            segment.burnTime = burnTime
            segment.smokeModifier = smokeModifier
            segment.trail = trail

            val lore = mutableListOf<Component>()
            lore.add(Component.translatable(
                "pyrotechnically.segment.thrust",
                RebarArgument.of("thrust", Units.NEWTONS.format(thrust))
            ))
            lore.add(Component.translatable(
                "pyrotechnically.segment.burn_time",
                RebarArgument.of("burn-time", UnitFormat.SECONDS.format(burnTime))
            ))
            if (smokeModifier != null) {
                lore.add(Component.translatable("pyrotechnically.segment.smoke_" + when (smokeModifier) {
                        PropulsionSmokeModifier.Smokeless -> "smokeless"
                        PropulsionSmokeModifier.Blocky -> "blocky"
                        PropulsionSmokeModifier.Campfire -> "campfire"
                }))
            }

            if (trail != null) {
                lore.add(Component.translatable(
                    "pyrotechnically.segment.trail",
                    RebarArgument.of("color", Util.colorFromConcreteMaterial(trail))
                ))
            }

            segment.stack.lore(lore)

            return segment
        }
    }
}