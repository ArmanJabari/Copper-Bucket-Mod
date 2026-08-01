package net.armanjabari.copperbucketmod.datagen;

import net.armanjabari.copperbucketmod.CopperBucketMod;
import net.armanjabari.copperbucketmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.TOOLS, ModItems.COPPER_BUCKET)
                        .pattern("C C")
                        .pattern(" C ")
                        .define('C', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.CHOCOLATE_MILK)
                        .pattern("CSC")
                        .pattern("CMC")
                        .pattern("CCC")
                        .define('M', ModItems.MILK_COPPER_BUCKET).define('C', Items.COCOA_BEANS).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.COCOA_BEANS), has(Items.COCOA_BEANS))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.CHOCOLATE_ICE_CREAM)
                        .pattern("CSC")
                        .pattern("CIC")
                        .pattern("CCC")
                        .define('I', ModItems.ICE_CREAM_BUCKET).define('C', Items.COCOA_BEANS).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.COCOA_BEANS), has(Items.COCOA_BEANS))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.APPLE_JUICE)
                        .pattern("ASA")
                        .pattern("ABA")
                        .pattern("AAA")
                        .define('B', ModItems.COPPER_BUCKET).define('A', Items.APPLE).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.APPLE_ICE_CREAM)
                        .pattern("ASA")
                        .pattern("AIA")
                        .pattern("AAA")
                        .define('I', ModItems.ICE_CREAM_BUCKET).define('A', Items.APPLE).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.CARROT_JUICE)
                        .pattern("CSC")
                        .pattern("CBC")
                        .pattern("CCC")
                        .define('B', ModItems.COPPER_BUCKET).define('C', Items.CARROT).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.CARROT), has(Items.CARROT))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.CARROT_ICE_CREAM)
                        .pattern("CSC")
                        .pattern("CIC")
                        .pattern("CCC")
                        .define('I', ModItems.ICE_CREAM_BUCKET).define('C', Items.CARROT).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.CARROT), has(Items.CARROT))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.SWEET_BERRIES_JUICE)
                        .pattern("RSR")
                        .pattern("RBR")
                        .pattern("RRR")
                        .define('B', ModItems.COPPER_BUCKET).define('R', Items.SWEET_BERRIES).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.SWEET_BERRIES_ICE_CREAM)
                        .pattern("RSR")
                        .pattern("RIR")
                        .pattern("RRR")
                        .define('I', ModItems.ICE_CREAM_BUCKET).define('R', Items.SWEET_BERRIES).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.MELON_JUICE)
                        .pattern("MSM")
                        .pattern("MBM")
                        .pattern("MMM")
                        .define('B', ModItems.COPPER_BUCKET).define('M', Items.MELON_SLICE).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.MELON_SLICE), has(Items.MELON_SLICE))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.MELON_ICE_CREAM)
                        .pattern("MSM")
                        .pattern("MIM")
                        .pattern("MMM")
                        .define('I', ModItems.ICE_CREAM_BUCKET).define('M', Items.MELON_SLICE).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.MELON_SLICE), has(Items.MELON_SLICE))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.GLOW_BERRIES_JUICE)
                        .pattern("GSG")
                        .pattern("GBG")
                        .pattern("GGG")
                        .define('B', ModItems.COPPER_BUCKET).define('G', Items.GLOW_BERRIES).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.GLOW_BERRIES), has(Items.GLOW_BERRIES))
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.GLOW_BERRIES_ICE_CREAM)
                        .pattern("GSG")
                        .pattern("GIG")
                        .pattern("GGG")
                        .define('I', ModItems.ICE_CREAM_BUCKET).define('G', Items.GLOW_BERRIES).define('S', Items.SUGAR)
                        .unlockedBy(getHasName(Items.GLOW_BERRIES), has(Items.GLOW_BERRIES))
                        .save(output);

                SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.MILK_COPPER_BUCKET), RecipeCategory.FOOD, CookingBookCategory.FOOD, ModItems.CREAM_BUCKET, 0.35F, 200)
                        .unlockedBy(getHasName(ModItems.MILK_COPPER_BUCKET), has(ModItems.MILK_COPPER_BUCKET))
                        .save(output, CopperBucketMod.MOD_ID + ":milk_copper_bucket_smelting");

                SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.MILK_COPPER_BUCKET), RecipeCategory.FOOD, ModItems.CREAM_BUCKET, 0.35F, 100)
                        .unlockedBy(getHasName(ModItems.MILK_COPPER_BUCKET), has(ModItems.MILK_COPPER_BUCKET))
                        .save(output, CopperBucketMod.MOD_ID + ":milk_copper_bucket_smoking");

                SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.COPPER_BUCKET), RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_INGOT, 0.1F, 200)
                        .unlockedBy(getHasName(ModItems.COPPER_BUCKET), has(ModItems.COPPER_BUCKET))
                        .save(output, CopperBucketMod.MOD_ID + ":copper_bucket_smelting");

                SimpleCookingRecipeBuilder.blasting(Ingredient.of(ModItems.COPPER_BUCKET), RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_INGOT, 0.1F, 100)
                        .unlockedBy(getHasName(ModItems.COPPER_BUCKET), has(ModItems.COPPER_BUCKET))
                        .save(output, CopperBucketMod.MOD_ID + ":copper_bucket_blasting");
            }
        };
    }

    @Override
    public String getName() {
        return "CopperBucketMod Recipes";
    }
}