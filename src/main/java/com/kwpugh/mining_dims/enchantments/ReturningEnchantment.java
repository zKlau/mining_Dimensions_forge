package com.kwpugh.mining_dims.enchantments;

import com.kwpugh.mining_dims.init.ItemInit;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

public class ReturningEnchantment extends Enchantment
{
    public ReturningEnchantment(Rarity weight, EnchantmentCategory target, EquipmentSlot... slotTypes)
    {
        super(weight, target, slotTypes);
    }

    @Override
    public int getMinCost(int level)
    {
        return 1 + 10 * (level - 1);
    }

    @Override
    public int getMaxCost(int level)
    {
        return this.getMinCost(level) + 50;
    }

    @Override
    public int getMaxLevel()
    {
        return 1;
    }

    @Override
    public boolean isTreasureOnly() {
        return true;
    }

    @Override
    public boolean canEnchant(ItemStack stack)
    {
        Item item = stack.getItem();
        if(item == ItemInit.MINING_TELEPORTER.get() ||
            item == ItemInit.CLIMBING_TELEPORTER.get() ||
                item == ItemInit.CAVING_TELEPORTER.get() ||
                item == ItemInit.HUNTING_TELEPORTER.get() ||
                item == ItemInit.NETHERING_TELEPORTER.get())
        {
            return true;
        }
        else
        {
            return false;
        }

    }
}