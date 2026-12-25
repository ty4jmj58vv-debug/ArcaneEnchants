package com.example.arcaneenchants.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantments;

/** Зачарование «Прыжок кузнечика». Логика находится в пакете event. */
public class GrasshopperJumpEnchantment extends Enchantment {
    public GrasshopperJumpEnchantment() {
        super(Rarity.UNCOMMON, EnchantmentCategory.ARMOR_LEGS, new EquipmentSlot[]{EquipmentSlot.LEGS});
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }

    @Override
    protected boolean checkCompatibility(Enchantment other) {
        return other != Enchantments.FALL_PROTECTION && super.checkCompatibility(other);
    }
}
