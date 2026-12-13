package io.github.lordidra.pyrotechnically

import io.github.lordidra.pyrotechnically.config.FuelConfig
import io.github.pylonmc.rebar.config.ConfigSection
import io.github.pylonmc.rebar.config.adapter.ConfigAdapter


object Config {

    object Propulsion {
        val propulsionConfig: ConfigSection = ConfigSection.copyResource(Pyrotechnically.instance, "segments/propulsion.yml")
        val fuels = propulsionConfig.getOrThrow(
            "fuels",
            ConfigAdapter.MAP.from(ConfigAdapter.ITEM_STACK, FuelConfig.Adapter)
        )
    }
}