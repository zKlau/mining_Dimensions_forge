package com.kwpugh.mining_dims.util;

import com.kwpugh.mining_dims.init.EnchantmentInit;
import com.kwpugh.mining_dims.init.MiningDimsRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class TeleporterUtil
{
    public static InteractionResultHolder<ItemStack> movePlayer(ResourceKey<Level> dimKey, Level world, Player player, InteractionHand hand)
    {
        ItemStack stack = player.getItemInHand(hand);
        ItemStack stack1 = player.getItemInHand(hand);

        int heightMax;
        int heightMin;

        if(world.isClientSide) return InteractionResultHolder.success(stack);

        if(player.isShiftKeyDown() && (EnchantmentHelper.getItemEnchantmentLevel(EnchantmentInit.RETURNING.get(), player.getItemBySlot(EquipmentSlot.MAINHAND)) > 0))
        {
            ServerLevel serverWorld = world.getServer().getLevel(Level.OVERWORLD);
            ServerPlayer serverPlayer = (ServerPlayer) player;

            if(serverPlayer.getRespawnPosition() != null)
            {
                BlockPos bedLoc = serverPlayer.getRespawnPosition();
                serverPlayer.stopRiding();

                serverPlayer.teleportTo(serverWorld, bedLoc.getX() + 0.5F, bedLoc.getY(), bedLoc.getZ() + 0.5F, serverPlayer.getYRot(), serverPlayer.getXRot());
                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.NEUTRAL, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));

                player.displayClientMessage(Component.translatable("item.mining_dims.teleporter4"), true);

                return InteractionResultHolder.success(stack1);
            }
            else
            {
                player.displayClientMessage(Component.translatable("item.mining_dims.teleporter5"), true);

                return InteractionResultHolder.success(stack);
            }
        }

        if(!player.isShiftKeyDown())
        {
            ServerLevel destWorld;
            ServerLevel overWorld = world.getServer().getLevel(Level.OVERWORLD);
            ServerLevel targetWorld = world.getServer().getLevel(dimKey);
            ServerPlayer serverPlayer = (ServerPlayer) player;
            ResourceKey<Level> currentWorldKey = world.dimension();

            if(currentWorldKey == dimKey)
            {
                destWorld = overWorld;
            }
            else
            {
                destWorld = targetWorld;
            }

            assert destWorld != null;
            ResourceKey<Level> destKey = destWorld.dimension();

            heightMax = getHeightMax(destKey);
            heightMin = getHeightMin(destKey);

            // Check a number of times for a safe spot
            for (int i = 1; i < 6; i++)
            {

                if (i == 1)
                {
                    serverPlayer.displayClientMessage(Component.translatable("item.mining_dims.teleporter1"), true);
                }

                if (i > 1)
                {
                    serverPlayer.displayClientMessage(Component.translatable("item.mining_dims.teleporter2"), true);
                }

                BlockPos playerLoc = player.blockPosition();
                Random rand = new Random();

                int x = Math.round(playerLoc.getX()) + rand.nextInt(10 + 5) - 5;
                int y = heightMax;
                int z = Math.round(playerLoc.getZ()) + rand.nextInt(10 + 5) - 5;

                LevelChunk chunk = destWorld.getChunk(x >> 4, z >> 4);

                while(y > heightMin)
                {
                    y--;
                    BlockPos groundPos = new BlockPos(x, y - 2, z);

                    boolean isAir = chunk.getBlockState(groundPos).isAir();
                    boolean isBedrock = chunk.getBlockState(groundPos).getBlock() == Blocks.BEDROCK;
                    boolean isLava = chunk.getBlockState(groundPos).getBlock() == Blocks.LAVA || chunk.getBlockState(groundPos).getBlock() == Blocks.MAGMA_BLOCK;
                    boolean canFit = (y - 2) > heightMin;

                    if (!isAir && !isBedrock && !isLava && canFit)
                    {
                        if(chunk.getBlockState(groundPos).getFluidState().getType() == Fluids.WATER) chunk.setBlockState(groundPos, Blocks.STONE.defaultBlockState(), false);

                        BlockPos legPos = new BlockPos(x, y - 1, z);

                        if (chunk.getBlockState(legPos).isAir())
                        {
                            BlockPos headPos = new BlockPos(x, y, z);

                            if (chunk.getBlockState(headPos).isAir())
                            {
                                serverPlayer.stopRiding();

                                Vec3 destVec = new Vec3(x, y, z);
                                serverPlayer.teleportTo(destWorld, destVec.x, destVec.y, destVec.z, player.getYRot(), player.getXRot());

                                serverPlayer.fallDistance = 0.0F;
                                world.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.NEUTRAL, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));

                                return InteractionResultHolder.success(stack);
                            }
                        }
                    }
                }
            }

            serverPlayer.displayClientMessage(Component.translatable("item.mining_dims.teleporter3"), true);
        }

        return InteractionResultHolder.success(stack);
    }

    private static int getHeightMax(ResourceKey<Level> destKey)
    {
        if(destKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY4)
        {
            return 120;
        }
        else
        {
            return 250;
        }
    }

    private static int getHeightMin(ResourceKey<Level> destKey)
    {
        if(destKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY || destKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY2 || destKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY5)
        {
            return 20;
        }
        else
        {
            return 61;
        }
    }
}
