package com.kwpugh.mining_dims.mixin;

import com.kwpugh.mining_dims.MiningDims;
import com.kwpugh.mining_dims.init.MiningDimsRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PiglinBrute.class)
public abstract class PiglinBruteEntityMixin extends AbstractPiglin
{
	public PiglinBruteEntityMixin(EntityType<? extends AbstractPiglin> entityType, Level world)
	{
		super(entityType, world);
	}

	@Inject(method="populateDefaultEquipmentSlots",at=@At("TAIL"),cancellable = true)
    private void miningDimsInitEquipment(RandomSource random, DifficultyInstance difficulty, CallbackInfo ci)
    {
        ResourceKey<Level> registryKey = level().dimension();
		if(registryKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY2)
        {
			if(MiningDims.CONFIG.GENERAL.enablePiglinBruteGear)
			{
				this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.NETHERITE_SWORD));
				this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.NETHERITE_HELMET));
				this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.NETHERITE_CHESTPLATE));
				this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(Items.NETHERITE_LEGGINGS));
				this.setItemSlot(EquipmentSlot.FEET, new ItemStack(Items.NETHERITE_BOOTS));
			}
		}
    }

	@Inject(method="hurt",at=@At("HEAD"),cancellable = true)
	public void miningdimsDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir)
	{
		ResourceKey<Level> registryKey = level().dimension();
		if(!this.level().isClientSide() && registryKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY2)
		{
			if((source.getEntity() instanceof Player) && source.is(net.minecraft.tags.DamageTypeTags.IS_PROJECTILE))
			{
				source.getEntity().hurt(level().damageSources().generic(), 5.0F);
			}
		}
	}

    @Inject(method="finalizeSpawn",at=@At("TAIL"),cancellable = true)
    public void miningdimsInitialize(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType spawnReason, @Nullable SpawnGroupData entityData, @Nullable CompoundTag entityTag, CallbackInfoReturnable<SpawnGroupData> cir)
    {
    	this.miningdimsApplyAttributeModifiers();
    }

    private void miningdimsApplyAttributeModifiers()
    {
    	double health = MiningDims.CONFIG.GENERAL.piglinBruteMaxHealth;
		double attack = MiningDims.CONFIG.GENERAL.piglinBruteAttackDamageBonus;
		double armor = MiningDims.CONFIG.GENERAL.piglinBruteArmorBonus;
		double speed = MiningDims.CONFIG.GENERAL.piglinBruteMovementBonus;

		ResourceKey<Level> registryKey = level().dimension();
		if(registryKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY2)
        {
	        this.getAttribute(Attributes.MAX_HEALTH).addPermanentModifier(new AttributeModifier("MiningDims Health Bonus", health, AttributeModifier.Operation.ADDITION));
	        this.getAttribute(Attributes.ATTACK_DAMAGE).addPermanentModifier(new AttributeModifier("MiningDims Attack Bonus", attack, AttributeModifier.Operation.ADDITION));
	        this.getAttribute(Attributes.ARMOR).addPermanentModifier(new AttributeModifier("MiningDims Armor Bonus", armor, AttributeModifier.Operation.ADDITION));
	        this.getAttribute(Attributes.MOVEMENT_SPEED).addPermanentModifier(new AttributeModifier("MiningDims Movement Bonus", speed, AttributeModifier.Operation.ADDITION));
		}
    }
}