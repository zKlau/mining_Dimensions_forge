package com.kwpugh.mining_dims.init;

import com.kwpugh.mining_dims.MiningDims;
import com.kwpugh.mining_dims.items.*;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ItemInit
{
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MiningDims.MOD_ID);

    // Teleporters
    public static final RegistryObject<Item> MINING_TELEPORTER = ITEMS.register("mining_teleporter",
            () -> new MiningTeleporter(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> CAVING_TELEPORTER = ITEMS.register("caving_teleporter",
            () -> new CavingTeleporter(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> CLIMBING_TELEPORTER = ITEMS.register("climbing_teleporter",
            () -> new ClimbingTeleporter(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> NETHERING_TELEPORTER = ITEMS.register("nethering_teleporter",
            () -> new NetheringTeleporter(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> HUNTING_TELEPORTER = ITEMS.register("hunting_teleporter",
            () -> new HuntingTeleporter(new Item.Properties().stacksTo(1)));

    // Regular items
    public static final RegistryObject<Item> DIAMOND_NUGGET = ITEMS.register("diamond_nugget",
            () -> new Item(new Item.Properties().stacksTo(64)));
    
    public static final RegistryObject<Item> NETHERITE_FRAGMENT = ITEMS.register("netherite_fragment",
            () -> new Item(new Item.Properties().stacksTo(64)));
}
