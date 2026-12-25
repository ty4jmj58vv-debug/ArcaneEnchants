package com.example.arcaneenchants.event;

import com.example.arcaneenchants.registry.ModEnchantments;
import com.example.arcaneenchants.util.EnchantUtils;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Прыжок кузнечика. */
public class MovementHandler {
    @SubscribeEvent
    public void onJump(LivingEvent.LivingJumpEvent event) {
        LivingEntity entity = event.getEntity();
        if (EnchantUtils.has(entity, EquipmentSlot.LEGS, ModEnchantments.GRASSHOPPER_JUMP)) {
            Vec3 v = entity.getDeltaMovement();
            entity.setDeltaMovement(v.x, v.y + 0.16, v.z); // примерно +1 блок
        }
    }

    @SubscribeEvent
    public void onFall(LivingFallEvent event) {
        LivingEntity entity = event.getEntity();
        // Не складывается с «Невесомостью» на ботинках
        boolean feather = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.FALL_PROTECTION,
                entity.getItemBySlot(EquipmentSlot.FEET)) > 0;
        if (!feather && EnchantUtils.has(entity, EquipmentSlot.LEGS, ModEnchantments.GRASSHOPPER_JUMP)) {
            event.setDamageMultiplier(event.getDamageMultiplier() * 0.5F);
        }
    }
}
