package net.armanjabari.copperbucketmod.events;

import net.armanjabari.copperbucketmod.item.ModItems;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;

public class ModBlockInteractionHandler {
    public static void register() {
        UseBlockCallback.EVENT.register((Player player, Level level, InteractionHand hand, BlockHitResult hitResult) -> {
            BlockPos pos = hitResult.getBlockPos();
            ItemStack heldItem = player.getItemInHand(hand);

            if (heldItem.is(ModItems.CREAM_BUCKET) && level.getBlockState(pos).is(Blocks.POWDER_SNOW)) {
                level.playSound(null, pos, SoundEvents.SNOW_BREAK, SoundSource.PLAYERS, 1.0F, 1.0F);
                level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_HIT, SoundSource.PLAYERS, 0.8F, 1.3F);

                ItemStack iceCreamBucket = new ItemStack(ModItems.ICE_CREAM_BUCKET);

                if (!level.isClientSide()) {
                    level.removeBlock(pos, false);
                    heldItem.shrink(1);

                    if (heldItem.isEmpty()) {
                        player.setItemInHand(hand, iceCreamBucket);
                    } else if (!player.getInventory().add(iceCreamBucket)) {
                        player.drop(iceCreamBucket, false);
                    }
                }

                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });
    }
}