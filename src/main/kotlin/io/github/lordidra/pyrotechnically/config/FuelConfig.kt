package io.github.lordidra.pyrotechnically.config

import io.github.pylonmc.rebar.config.adapter.ConfigAdapter

class FuelConfig(val thrust: Float) {
    object Adapter : ConfigAdapter<FuelConfig> {
        override val type = FuelConfig::class.java

        override fun convert(value: Any): FuelConfig {
            val map = (value as? Map<*, *>) ?: throw IllegalArgumentException("Propulsion entry must be a map")
            var thrust: Float? = null

            for ((k, v) in map) {
                when (k as String) {
                    "thrust" -> thrust = v as Float
                    else -> throw IllegalArgumentException("Unknown option $k")
                }
            }

            if (thrust == null) {
                throw IllegalArgumentException("Key 'thrust' was not provided")
            }

            return FuelConfig(thrust)
        }
    }
}