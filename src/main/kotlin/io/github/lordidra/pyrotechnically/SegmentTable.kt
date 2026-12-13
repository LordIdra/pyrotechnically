package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.block.RebarBlock
import io.github.pylonmc.rebar.block.context.BlockCreateContext
import io.github.pylonmc.rebar.block.interfaces.EntityHolderRebarBlock
import io.github.pylonmc.rebar.datatypes.RebarSerializers
import io.github.pylonmc.rebar.entity.EntityStorage
import io.github.pylonmc.rebar.entity.display.ItemDisplayBuilder
import io.github.pylonmc.rebar.entity.display.TextDisplayBuilder
import io.github.pylonmc.rebar.entity.display.transform.LineBuilder
import io.github.pylonmc.rebar.entity.display.transform.TransformBuilder
import io.papermc.paper.persistence.PersistentDataKey
import net.kyori.adventure.text.Component
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.block.Block
import org.bukkit.entity.Display
import org.bukkit.entity.ItemDisplay
import org.bukkit.entity.TextDisplay
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataContainer
import org.joml.Vector3f

class SegmentTable : RebarBlock, EntityHolderRebarBlock {

    private val nodes: MutableList<String>
    private val branches: List<List<String>> = listOf(
        listOf("1a", "1b"),
        listOf("2a")
    )

    constructor(block: Block, context: BlockCreateContext) : super(block, context) {
        nodes = mutableListOf()
        addEntity("table_top", SegmentTableTop(block.location.toCenterLocation().add(0.0, 0.6, 0.0)))
        addNode("root", null, block.location.toCenterLocation().add(0.0, 0.7, 0.0))
        addNode("1a", "root", block.location.toCenterLocation().add(0.0, 0.7, 0.3))
        addNode("1b", "root", block.location.toCenterLocation().add(0.2, 0.7, 0.5))
        addNode("2a", "root", block.location.toCenterLocation().add(0.15, 0.7, -0.4))
    }

    constructor(block: Block, pdc: PersistentDataContainer) : super(block, pdc) {
        nodes = pdc.get(NODES_KEY)!!
    }

    override fun write(pdc: PersistentDataContainer) {
        pdc.set(NODES_KEY, nodes)
    }

    override fun postInitialise() {
        for (name in nodes) {
            EntityStorage.whenEntityLoads<SegmentTableNodeSelector>(getHeldEntityUuidOrThrow("node_selector_$name")) { entity ->
                entity.onInteractCallback = { event, position ->
                    if (event.hand != null) {
                        val itemDisplay = getHeldEntityOrThrow(ItemDisplay::class.java, "node_item_$name")
                        if (!itemDisplay.itemStack.isEmpty) {
                            position.world.dropItemNaturally(position, itemDisplay.itemStack)
                        }

                        updateItem(name, event.item)
                        event.player.inventory.setItem(event.hand!!, null)
                    }
                }
            }
        }
    }

    //override fun onInteractedWith(event: PlayerInteractEvent, priority: EventPriority) {
    //    if (!event.action.isRightClick
    //        || event.player.isSneaking
    //        || !RebarItem.isRebarItem(event.item)
    //        || event.item?.type != Material.PAPER) {
    //        return
    //    }

    //    val mainItem = getHeldEntityOrThrow(ItemDisplay::class.java, "node_item_root").itemStack

    //    for (branch in branches) {
    //        val items = branch.map {
    //            getHeldEntityOrThrow(ItemDisplay::class.java, "node_item_$it").itemStack
    //        }.filter { !it.isEmpty }

    //        println(items)
    //        if (!items.isEmpty()) {
    //            val modifier = toSegmentModifier(items)
    //            println(modifier)
    //        }
    //    }
    //}

    fun addNode(name: String, previous: String?, location: Location) {
        nodes.add(name)
        addEntity("node_selector_$name", SegmentTableNodeSelector(location))
        addEntity("node_item_$name", ItemDisplayBuilder()
            .billboard(Display.Billboard.VERTICAL)
            .transformation(TransformBuilder()
                .translate(0.0, 0.2, 0.0)
                .scale(0.1)
            )
            .build(location)
        )
        
        addEntity("node_count_$name", TextDisplayBuilder()
            .billboard(Display.Billboard.VERTICAL)
            .backgroundColor(Color.fromARGB(0, 0, 0, 0))
            .transformation(TransformBuilder()
                .translate(0.0, 0.3, 0.0)
                .scale(0.6)
            )
            .build(location)
        )

        if (previous != null) {
            val offset = getHeldEntityOrThrow("node_selector_$previous").location.clone()
                .subtract(location)
                .toVector()
                .toVector3f()
            addEntity("line_from_${previous}_to_$name", ItemDisplayBuilder()
                .material(Material.GRAY_CONCRETE)
                .transformation(LineBuilder()
                    .from(Vector3f())
                    .to(offset)
                    .thickness(0.05)
                    .build()
                )
                .build(location)
            )
        }
    }

    fun updateItem(node: String, item: ItemStack?) {
        getHeldEntityOrThrow(ItemDisplay::class.java, "node_item_$node")
            .setItemStack(item)
        getHeldEntityOrThrow(TextDisplay::class.java, "node_count_$node")
            .text(item?.amount?.let { Component.text(it) })
    }

    companion object {
        val NODES_KEY = PersistentDataKey.of(
            Keys.key("nodes"),
            RebarSerializers.LIST.listTypeFrom(RebarSerializers.STRING)
        )

        fun toSegmentModifier(items: List<ItemStack>): SegmentModifier? {
            val fuelConfigs = items.mapNotNull { item ->
                Config.Propulsion.fuels.firstNotNullOfOrNull { (fuel, amount) ->
                    if (item.isSimilar(fuel)) {
                        amount
                    } else {
                        null
                    }
                }
            }
            if (fuelConfigs.size == items.size) {
                return SegmentModifier.FuelModifier(fuelConfigs.map { it.thrust }.reduce(Float::times))
            }

            return null
        }
    }
}