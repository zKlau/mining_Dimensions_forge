package com.kwpugh.mining_dims.mixin;

import com.kwpugh.mining_dims.MiningDims;
import com.kwpugh.mining_dims.init.MiningDimsRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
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

@Mixin(Piglin.class)
public abstract class PiglinEntityMixin extends AbstractPiglin
{
	public PiglinEntityMixin(EntityType<? extends AbstractPiglin> entityType, Level world)
	{
		super(entityType, world);
	}

	@Inject(method="populateDefaultEquipmentSlots",at=@At("TAIL"),cancellable = true)
    private void miningDimsInitEquipment(RandomSource random, DifficultyInstance difficulty, CallbackInfo ci)
    {
        ResourceKey<Level> registryKey = level().dimension();
		if(registryKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY2)
        {
        	if(MiningDims.CONFIG.GENERAL.enablePiglinGear)
			{
				this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.GOLDEN_SWORD));
				this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.GOLDEN_HELMET));
				this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.GOLDEN_CHESTPLATE));
				this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(Items.GOLDEN_LEGGINGS));
				this.setItemSlot(EquipmentSlot.FEET, new ItemStack(Items.GOLDEN_BOOTS));
			}
		}
    }

    @Inject(method="finalizeSpawn",at=@At("TAIL"),cancellable = true)
    public void miningdimsApplyAttributeModifiersInitialize(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType spawnReason, @Nullable SpawnGroupData entityData, @Nullable CompoundTag entityTag, CallbackInfoReturnable<SpawnGroupData> cir)
    {
    	this.miningdimsApplyAttributeModifiersApplyAttributeModifiers();
    }

    private void miningdimsApplyAttributeModifiersApplyAttributeModifiers()
    {
		double health = MiningDims.CONFIG.GENERAL.piglinMaxHealth;
		double attack = MiningDims.CONFIG.GENERAL.piglinAttackDamageBonus;
		double armor = MiningDims.CONFIG.GENERAL.piglinArmorBonus;
		double speed = MiningDims.CONFIG.GENERAL.piglinMovementBonus;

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