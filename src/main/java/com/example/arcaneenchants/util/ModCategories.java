package com.example.arcaneenchants.util;

import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

/** Свои категории предметов: в ванилле нет отдельных «кирка» и «элитры». */
public final class ModCategories {
    public static final EnchantmentCategory PICKAXE =
            EnchantmentCategory.create("ARCANE_PICKAXE", item -> item instanceof PickaxeItem);
    public static final EnchantmentCategory ELYTRA =
            EnchantmentCategory.create("ARCANE_ELYTRA", item -> item instanceof ElytraItem);

    private ModCategories() {}
}
