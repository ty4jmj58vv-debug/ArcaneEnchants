package com.example.arcaneenchants.enchantment;

import com.example.arcaneenchants.util.ModCategories;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;

/** Зачарование «Самопочинка». Логика находится в пакете event. */
public class AutoRepairEnchantment extends Enchantment {
    public AutoRepairEnchantment() {
        super(Rarity.RARE, ModCategories.PICKAXE, new EquipmentSlot[]{EquipmentSlot.MAINHAND});
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }
}
