package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.entity.EntityStorage
import io.github.pylonmc.rebar.entity.RebarEntity
import io.github.pylonmc.rebar.entity.display.ItemDisplayBuilder
import io.github.pylonmc.rebar.entity.display.transform.TransformBuilder
import io.github.pylonmc.rebar.entity.interfaces.InteractableRebarItemDisplay
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.entity.ItemDisplay
import org.bukkit.event.player.PlayerInteractEvent

class SegmentTableTop : RebarEntity<ItemDisplay>, InteractableRebarItemDisplay {

    var onInteractCallback: ((PlayerInteractEvent, Location) -> Unit)? = null

    constructor(entity: ItemDisplay) : super(entity)

    constructor(key: NamespacedKey, entity: ItemDisplay) : super(key, entity)

    constructor(location: Location) : super(Keys.SEGMENT_TABLE_NODE_SELECTOR, makeEntity(location)) {
        EntityStorage.add(this)
    }

    override fun onInteract(event: PlayerInteractEvent, interactionLocation: Location) {
        println("node selector interacted with")
        onInteractCallback?.invoke(event, interactionLocation)
    }

    companion object {
        fun makeEntity(location: Location) = ItemDisplayBuilder()
            .material(Material.BLACK_CONCRETE_POWDER)
            .transformation(
                TransformBuilder()
                    .scale(1.6, 0.2, 1.6)
            )
            .build(location)
    }
}