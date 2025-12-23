package com.kwpugh.mining_dims.world;

import com.kwpugh.mining_dims.MiningDims;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = MiningDims.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class OreBiomeModifications
{
    public static final ResourceKey<PlacedFeature> ORE_EXTRA_DIAMOND_DEEPSLATE = 
        ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(MiningDims.MOD_ID, "ore_extra_diamond_deepslate"));
    
    public static final ResourceKey<PlacedFeature> ORE_EXTRA_ANCIENT_DEBRIS = 
        ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(MiningDims.MOD_ID, "ore_extra_ancient_debris"));

    public static void init()
    {
    }
}
