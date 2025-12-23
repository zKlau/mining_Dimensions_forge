package com.kwpugh.mining_dims.mixin;

import com.kwpugh.mining_dims.MiningDims;
import com.kwpugh.mining_dims.init.MiningDimsRegistry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Vex.class)
public abstract class VexEntityMixin extends Monster
{
	public VexEntityMixin(EntityType<? extends Monster> entityType, Level world)
	{
		super(entityType, world);
	}

	@Inject(method="populateDefaultEquipmentSlots",at=@At("TAIL"),cancellable = true)
	private void miningDimsInitEquipment(RandomSource random, DifficultyInstance difficulty, CallbackInfo ci)
	{
		ResourceKey<Level> registryKey = level().dimension();
		if(registryKey == MiningDimsRegistry.MININGDIMS_WORLD_KEY2)
        {
        	if(MiningDims.CONFIG.GENERAL.enableVexGear)
			{
				this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.NETHERITE_SWORD));
			}
		}
	}
}