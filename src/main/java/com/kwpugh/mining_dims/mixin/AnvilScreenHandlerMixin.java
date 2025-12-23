package com.kwpugh.mining_dims.mixin;

import com.kwpugh.mining_dims.util.TeleporterAnvilAction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AnvilMenu.class)
public class AnvilScreenHandlerMixin
{
    @Shadow @Final private DataSlot cost;
    @Shadow private String itemName;

    @Inject(method = "mayPickup", at = @At("HEAD"), cancellable = true)
    public void miningdimsCanTakeOutput(Player player, boolean present, CallbackInfoReturnable<Boolean> cir)
    {
        ForgingScreenHandlerAccessor accessor = (ForgingScreenHandlerAccessor) (Object) this;

        if(accessor.getInputSlots().getItem(1).getItem().equals(Items.BLUE_BED))
        {
            cir.setReturnValue(cost.get() <= player.experienceLevel);
            cir.cancel();
        }
    }

    @Inject(method = "createResult", at = @At("HEAD"), cancellable = true)
    public void miningdimsUpdateResult(CallbackInfo ci)
    {
        ForgingScreenHandlerAccessor accessor = (ForgingScreenHandlerAccessor) this;

        TeleporterAnvilAction.anvilAction(accessor, cost, itemName, ci);
    }
}
