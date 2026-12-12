package io.github.username.exampleaddon

import io.github.pylonmc.rebar.addon.RebarAddon
import org.bukkit.Material
import org.bukkit.plugin.java.JavaPlugin
import java.util.Locale

@Suppress("unused")
class ExampleAddon : JavaPlugin(), RebarAddon {

    override fun onEnable() {
        registerWithRebar()
        instance = this
    }

    override val javaPlugin: JavaPlugin = this
    override val material = Material.DEAD_BUSH
    override val defaultLanguage: Locale = Locale.ENGLISH

    companion object {
        lateinit var instance: ExampleAddon
            private set
    }
}
