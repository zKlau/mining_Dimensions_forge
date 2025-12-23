package com.kwpugh.mining_dims.mixin;

import com.kwpugh.mining_dims.MiningDims;
import com.kwpugh.mining_dims.init.MiningDimsRegistry;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixinDrops extends Entity
{
    double dropChance = MiningDims.CONFIG.GENERAL.gearDropChannce;

    public LivingEntityMixinDrops(EntityType<? extends Animal> entityType, Level level)
    {
        super(entityType, level);
    }

    @Inject(method="die",at=@At("HEAD"),cancellable = true)
    public void onKilledBy(DamageSource damageSource, CallbackInfo ci)
    {
        if(!this.level().isClientSide)
        {
            Random random = new Random();

            if (damageSource.getEntity() instanceof Player)
            {
                ResourceKey<Level> registryKey = level().dimension();
                LivingEntity victim = (LivingEntity) (Object) this;

                double r = random.nextDouble();
                if(r < dropChance && registryKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY2)
                {
                    ItemStack main = victim.getItemBySlot(EquipmentSlot.MAINHAND);
                    victim.spawnAtLocation(main);

                    ItemStack off = victim.getItemBySlot(EquipmentSlot.OFFHAND);
                    victim.spawnAtLocation(off);

                    ItemStack head = victim.getItemBySlot(EquipmentSlot.HEAD);
                    victim.spawnAtLocation(head);

                    ItemStack chest = victim.getItemBySlot(EquipmentSlot.CHEST);
                    victim.spawnAtLocation(chest);

                    ItemStack legs = victim.getItemBySlot(EquipmentSlot.LEGS);
                    victim.spawnAtLocation(legs);

                    ItemStack feet = victim.getItemBySlot(EquipmentSlot.FEET);
                    victim.spawnAtLocation(feet);
                }
            }
        }
    }
}