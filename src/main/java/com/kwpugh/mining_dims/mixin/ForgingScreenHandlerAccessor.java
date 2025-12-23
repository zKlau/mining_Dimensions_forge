package com.kwpugh.mining_dims.mixin;

import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.Container;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(net.minecraft.world.inventory.ItemCombinerMenu.class)
public interface ForgingScreenHandlerAccessor
{
    @Accessor
    Container getInputSlots();

    @Accessor
    ResultContainer getResultSlots();
}