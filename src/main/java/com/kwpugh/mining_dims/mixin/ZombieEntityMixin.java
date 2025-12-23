package com.kwpugh.mining_dims.mixin;

import com.kwpugh.mining_dims.MiningDims;
import com.kwpugh.mining_dims.init.MiningDimsRegistry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Zombie.class)
public abstract class ZombieEntityMixin extends Mob
{
    private ZombieEntityMixin(EntityType<? extends Monster> entityType, Level world)
    {
		super(entityType, world);
	}

	@Inject(method="populateDefaultEquipmentSlots",at=@At("TAIL"),cancellable = true)
	private void miningdimsInitEquipment(RandomSource random, DifficultyInstance difficulty, CallbackInfo ci)
	{
		ResourceKey<Level> registryKey = level().dimension();
		if(registryKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY2)
		{
			this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.DIAMOND_SWORD));
			this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.DIAMOND_HELMET));
			this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.DIAMOND_CHESTPLATE));
			this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(Items.DIAMOND_LEGGINGS));
			this.setItemSlot(EquipmentSlot.FEET, new ItemStack(Items.DIAMOND_BOOTS));
		}
	}

	@Inject(method="hurt",at=@At("HEAD"),cancellable = true)
	public void miningdimsApplyAttributeModifiersDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir)
	{
		Entity self = (Entity) (Object) this;
		if(self instanceof Zombie)
		{
			Zombie zombie = (Zombie) self;
		}

		ResourceKey<Level> registryKey = level().dimension();
		if(!this.level().isClientSide() && registryKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY2)
		{
			if((source.getEntity() instanceof Player) && source.is(net.minecraft.tags.DamageTypeTags.IS_PROJECTILE))
			{
				source.getEntity().hurt(level().damageSources().generic(), 5.0F);
			}
		}
	}

	@Inject(method="addAdditionalSaveData",at=@At("TAIL"),cancellable = true)
	public void miningDimsApplyAttributeModifiers(net.minecraft.nbt.CompoundTag tag, CallbackInfo ci)
	{
		double health = MiningDims.CONFIG.GENERAL.zombieMaxHealth;
		double attack = MiningDims.CONFIG.GENERAL.zombieAttackDamageBonus;
		double armor = MiningDims.CONFIG.GENERAL.zombieArmorBonus;
		double speed = MiningDims.CONFIG.GENERAL.zombieMovementBonus;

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