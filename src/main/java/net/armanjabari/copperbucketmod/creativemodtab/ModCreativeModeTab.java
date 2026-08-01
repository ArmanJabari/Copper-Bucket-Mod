package net.armanjabari.copperbucketmod.creativemodtab;

import net.armanjabari.copperbucketmod.CopperBucketMod;
import net.armanjabari.copperbucketmod.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTab {

    public static final CreativeModeTab COPPER_BUCKET_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(CopperBucketMod.MOD_ID, "copper_bucket_tab"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.WATER_COPPER_BUCKET))
                    .title(Component.translatable("creativemodetab.copperbucketmod.copper_bucket_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.COPPER_BUCKET);
                        output.accept(ModItems.MILK_COPPER_BUCKET);
                        output.accept(ModItems.CREAM_BUCKET);
                        output.accept(ModItems.ICE_CREAM_BUCKET);
                        output.accept(ModItems.CHOCOLATE_MILK);
                        output.accept(ModItems.CHOCOLATE_ICE_CREAM);
                        output.accept(ModItems.APPLE_JUICE);
                        output.accept(ModItems.APPLE_ICE_CREAM);
                        output.accept(ModItems.CARROT_JUICE);
                        output.accept(ModItems.CARROT_ICE_CREAM);
                        output.accept(ModItems.SWEET_BERRIES_JUICE);
                        output.accept(ModItems.SWEET_BERRIES_ICE_CREAM);
                        output.accept(ModItems.MELON_JUICE);
                        output.accept(ModItems.MELON_ICE_CREAM);
                        output.accept(ModItems.GLOW_BERRIES_JUICE);
                        output.accept(ModItems.GLOW_BERRIES_ICE_CREAM);
                    })
                    .build());


    public static void registerModCreativeModeTabs() {
        CopperBucketMod.LOGGER.info("Registering Creative Mode Tabs for " + CopperBucketMod.MOD_ID);
    }
}
