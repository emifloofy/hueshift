package fyi.floo.hueshift

import net.fabricmc.api.ModInitializer
import net.minecraft.network.chat.Component
import org.slf4j.LoggerFactory

object HueShift : ModInitializer {
    private val logger = LoggerFactory.getLogger("hueshift")

	override fun onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		logger.info("Hello Fabric world!")
	}
}