package com.kwpugh.mining_dims;

import com.kwpugh.mining_dims.config.MiningDimsConfig;
import com.kwpugh.mining_dims.init.*;
import com.kwpugh.mining_dims.util.MiningDimsGroup;
import com.kwpugh.mining_dims.world.OreBiomeModifications;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import me.shedaniel.autoconfig.serializer.PartitioningSerializer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MiningDims.MOD_ID)
public class MiningDims
{
	public static final String MOD_ID = "mining_dims";

    public static final ResourceLocation MOD_DIMENSION_ID = new ResourceLocation(MiningDims.MOD_ID, "mining_dim");  // 384 -64
    public static final ResourceLocation MOD_DIMENSION2_ID = new ResourceLocation(MiningDims.MOD_ID, "hunting_dim"); // 384 -64
    public static final ResourceLocation MOD_DIMENSION3_ID = new ResourceLocation(MiningDims.MOD_ID, "caving_dim");  // 384 -64
    public static final ResourceLocation MOD_DIMENSION4_ID = new ResourceLocation(MiningDims.MOD_ID, "nethering_dim"); // 128 0
    public static final ResourceLocation MOD_DIMENSION5_ID = new ResourceLocation(MiningDims.MOD_ID, "climbing_dim");  // 384 -64

    public static final MiningDimsConfig CONFIG = AutoConfig.register(MiningDimsConfig.class, PartitioningSerializer.wrap(JanksonConfigSerializer::new)).getConfig();

    public MiningDims()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        IEventBus forgeEventBus = MinecraftForge.EVENT_BUS;

        BlockInit.BLOCKS.register(modEventBus);
        ItemInit.ITEMS.register(modEventBus);
        EnchantmentInit.ENCHANTMENTS.register(modEventBus);
        MiningDimsGroup.CREATIVE_MODE_TABS.register(modEventBus);
        
        modEventBus.addListener(this::commonSetup);
        
        forgeEventBus.register(this);
    }
    
    private void commonSetup(final FMLCommonSetupEvent event)
    {
        event.enqueueWork(() -> {
            MiningDimsRegistry.setupDimension();
            OreBiomeModifications.init();
        });
    }
}