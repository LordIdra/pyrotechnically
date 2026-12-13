package io.github.lordidra.pyrotechnically

import io.github.pylonmc.rebar.addon.RebarAddon
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.plugin.java.JavaPlugin
import java.util.Locale

class Pyrotechnically : JavaPlugin(), RebarAddon {

    override fun onEnable() {
        registerWithRebar()
        instance = this
        Items.initialize()
        Entities.initialize()
    }

    override val javaPlugin: JavaPlugin = this
    override val material = Material.FIRE_CHARGE
    override val defaultLanguage: Locale = Locale.ENGLISH

    companion object {
        lateinit var instance: Pyrotechnically
            private set
    }
}
