package net.armanjabari.copperbucketmod;

import net.armanjabari.copperbucketmod.creativemodtab.ModCreativeModeTab;
import net.armanjabari.copperbucketmod.events.ModBlockInteractionHandler;
import net.armanjabari.copperbucketmod.events.ModEntityInteractionHandler;
import net.armanjabari.copperbucketmod.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CopperBucketMod implements ModInitializer {
	public static final String MOD_ID = "copperbucketmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTab.registerModCreativeModeTabs();
		ModItems.registerModItems();
		ModEntityInteractionHandler.register();
		ModBlockInteractionHandler.register();
	}
}