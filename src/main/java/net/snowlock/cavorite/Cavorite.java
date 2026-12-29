package net.snowlock.cavorite;
import net.snowlock.cavorite.items.ModItems;
import net.snowlock.cavorite.block.ModBlocks;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Cavorite implements ModInitializer {
	public static final String MOD_ID = "cavorite";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Cavorite Initialised.");
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
