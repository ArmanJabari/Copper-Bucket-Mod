package net.armanjabari.copperbucketmod.item;

import net.armanjabari.copperbucketmod.CopperBucketMod;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.level.Level;

import java.util.function.Function;

public class ModItems {
    public static final Item COPPER_BUCKET = registerItem("copper_bucket", properties -> new Item(properties.stacksTo(16)));

    public static final Item MILK_COPPER_BUCKET = registerItem("milk_copper_bucket", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build(), Consumables.defaultDrink().build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.removeAllEffects();
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item CREAM_BUCKET = registerItem("cream_bucket", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3f).build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item ICE_CREAM_BUCKET = registerItem("ice_cream_bucket", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item CHOCOLATE_MILK = registerItem("chocolate_milk", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build(), Consumables.defaultDrink().build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.SPEED, 2400, 1));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item CHOCOLATE_ICE_CREAM = registerItem("chocolate_ice_cream", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6f).build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.SPEED, 4200, 1));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item APPLE_JUICE = registerItem("apple_juice", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build(), Consumables.defaultDrink().build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2400, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item APPLE_ICE_CREAM = registerItem("apple_ice_cream", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6f).build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 4200, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item CARROT_JUICE = registerItem("carrot_juice", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build(), Consumables.defaultDrink().build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 2400, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item CARROT_ICE_CREAM = registerItem("carrot_ice_cream", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6f).build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 4200, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item SWEET_BERRIES_JUICE = registerItem("sweet_berries_juice", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build(), Consumables.defaultDrink().build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 2400, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item SWEET_BERRIES_ICE_CREAM = registerItem("sweet_berries_ice_cream", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6f).build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 4200, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item MELON_JUICE = registerItem("melon_juice", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build(), Consumables.defaultDrink().build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 2400, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item MELON_ICE_CREAM = registerItem("melon_ice_cream", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6f).build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 4200, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item GLOW_BERRIES_JUICE = registerItem("glow_berries_juice", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build(), Consumables.defaultDrink().build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 2400, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item GLOW_BERRIES_ICE_CREAM = registerItem("glow_berries_ice_cream", properties -> new Item(properties.stacksTo(1).food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.6f).build())) {
        @Override
        public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 4200, 0));
            }
            ItemStack itemStack = super.finishUsingItem(stack, level, livingEntity);
            if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
                return itemStack;
            }
            return new ItemStack(COPPER_BUCKET);
        }
    });

    public static final Item WATER_COPPER_BUCKET = registerItem("water_copper_bucket", Item::new);

    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(CopperBucketMod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(CopperBucketMod.MOD_ID, name)))));
    }

    public static void registerModItems() {
        CopperBucketMod.LOGGER.info("Register Mod Items " + CopperBucketMod.MOD_ID);
    }
}