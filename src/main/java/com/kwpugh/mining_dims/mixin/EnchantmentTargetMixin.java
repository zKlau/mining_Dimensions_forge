package com.kwpugh.mining_dims.mixin;

import com.kwpugh.mining_dims.items.BaseTeleporter;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net/minecraft/world/item/enchantment/EnchantmentCategory$2")
public class EnchantmentTargetMixin
{
    @Inject(method = "Lnet/minecraft/world/item/enchantment/EnchantmentCategory$2;canEnchant(Lnet/minecraft/world/item/Item;)Z", at = @At("HEAD"), cancellable = true)
    private void miningdimsIsAcceptableItem(Item item, CallbackInfoReturnable<Boolean> cir)
    {
        if (item instanceof BaseTeleporter)
        {
            cir.setReturnValue(true);
        }
    }
}