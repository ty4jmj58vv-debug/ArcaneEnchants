package com.example.arcaneenchants.enchantment;

import com.example.arcaneenchants.util.ModCategories;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;

/** Зачарование «Кладовая». Логика находится в пакете event. */
public class HoardEnchantment extends Enchantment {
    public HoardEnchantment() {
        super(Rarity.RARE, ModCategories.ELYTRA, new EquipmentSlot[]{EquipmentSlot.CHEST});
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }
}
