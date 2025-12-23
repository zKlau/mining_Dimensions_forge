package com.kwpugh.mining_dims.util;

import com.kwpugh.mining_dims.init.EnchantmentInit;
import com.kwpugh.mining_dims.mixin.ForgingScreenHandlerAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.network.chat.Component;
import org.apache.commons.lang3.StringUtils;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class TeleporterAnvilAction
{
    public static void anvilAction(ForgingScreenHandlerAccessor accessor, DataSlot levelCost, String newItemName, CallbackInfo ci)
    {
        if(accessor.getInputSlots().getItem(1).getItem().equals(Items.WHITE_BED))
        {
            ItemStack result = accessor.getInputSlots().getItem(0).copy();
            result.enchant(EnchantmentInit.RETURNING.get(), 1);

            if (!StringUtils.isBlank(newItemName))
            {
                result.setHoverName(Component.translatable(newItemName));
            }
            else
            {
                result.resetHoverName();
            }

            accessor.getResultSlots().setItem(0, result);
            levelCost.set(30);
            ci.cancel();
        }
    }
}
