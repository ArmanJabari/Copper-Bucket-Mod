package net.armanjabari.copperbucketmod.events;

import net.armanjabari.copperbucketmod.item.ModItems;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class ModEntityInteractionHandler {
    public static void register() {
        UseEntityCallback.EVENT.register((Player player, Level level, InteractionHand hand, Entity entity, EntityHitResult hitResult) -> {

            if (entity.getType() == EntityTypes.COW && entity instanceof LivingEntity livingEntity && !livingEntity.isBaby()) {
                ItemStack heldItem = player.getItemInHand(hand);

                if (heldItem.is(ModItems.COPPER_BUCKET)) {
                    player.playSound(SoundEvents.COW_MILK, 1.0F, 1.0F);
                    ItemStack milkBucket = new ItemStack(ModItems.MILK_COPPER_BUCKET);

                    heldItem.shrink(1);

                    if (heldItem.isEmpty()) {
                        player.setItemInHand(hand, milkBucket);
                    } else if (!player.getInventory().add(milkBucket)) {
                        player.drop(milkBucket, false);
                    }

                    return InteractionResult.SUCCESS;
                }
            }
            return InteractionResult.PASS;
        });
    }
}