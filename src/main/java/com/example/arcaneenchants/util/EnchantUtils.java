package com.example.arcaneenchants.util;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.registries.RegistryObject;

/** Вспомогательные методы. */
public final class EnchantUtils {
    private EnchantUtils() {}

    /** Уровень зачарования на предмете в указанном слоте. */
    public static int level(LivingEntity entity, EquipmentSlot slot, RegistryObject<Enchantment> ench) {
        return EnchantmentHelper.getItemEnchantmentLevel(ench.get(), entity.getItemBySlot(slot));
    }

    public static boolean has(LivingEntity entity, EquipmentSlot slot, RegistryObject<Enchantment> ench) {
        return level(entity, slot, ench) > 0;
    }
}
