package com.kwpugh.mining_dims.util;

import com.kwpugh.mining_dims.MiningDims;
import com.kwpugh.mining_dims.init.ItemInit;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class MiningDimsGroup
{
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MiningDims.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MINING_DIMS_TAB = CREATIVE_MODE_TABS.register("mining_dims_group",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ItemInit.MINING_TELEPORTER.get()))
                    .title(Component.translatable("itemGroup.mining_dims.mining_dims_group"))
                    .displayItems((parameters, output) -> {
                        output.accept(ItemInit.MINING_TELEPORTER.get());
                        output.accept(ItemInit.CLIMBING_TELEPORTER.get());
                        output.accept(ItemInit.CAVING_TELEPORTER.get());
                        output.accept(ItemInit.HUNTING_TELEPORTER.get());
                        output.accept(ItemInit.NETHERING_TELEPORTER.get());

                        output.accept(ItemInit.DIAMOND_NUGGET.get());
                        output.accept(ItemInit.NETHERITE_FRAGMENT.get());
                    })
                    .build());
}

//    public static final ItemGroup MINING_DIMS_GROUP = new FabricItemGroup(new Identifier(MiningDims.MOD_ID, "mining_dims_group"))
//    {
//        @Override
//        public ItemStack createIcon()
//        {
//            return new ItemStack(ItemInit.MINING_TELEPORTER);
//        }
//
//        @Override
//        protected void addItems(FeatureSet enabledFeatures, Entries entries, boolean haPermission)
//        {
//            entries.add(BlockInit.MINING_PORTAL_BLOCK);
//            entries.add(BlockInit.CLIMBING_PORTAL_BLOCK);
//            entries.add(BlockInit.CAVING_PORTAL_BLOCK);
//            entries.add(BlockInit.HUNTING_PORTAL_BLOCK);
//            entries.add(BlockInit.NETHERING_PORTAL_BLOCK);
//
//            entries.add(ItemInit.MINING_TELEPORTER);
//            entries.add(ItemInit.CLIMBING_TELEPORTER);
//            entries.add(ItemInit.CAVING_TELEPORTER);
//            entries.add(ItemInit.HUNTING_TELEPORTER);
//            entries.add(ItemInit.NETHERING_TELEPORTER);
//        }
//    };
