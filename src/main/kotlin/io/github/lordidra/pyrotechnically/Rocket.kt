package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.item.RebarItem
import io.github.pylonmc.rebar.item.interfaces.InteractRebarItemHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.ItemStack

class Rocket(stack: ItemStack) : RebarItem(stack), InteractRebarItemHandler {

    override fun onInteract(event: PlayerInteractEvent, priority: EventPriority) {
        if (event.action.isRightClick && !event.player.isSneaking && event.interactionPoint != null) {
            RocketEntity(event.interactionPoint!!)
        }
    }
}