package com.example.arcaneenchants.event;

import com.example.arcaneenchants.registry.ModEnchantments;
import com.example.arcaneenchants.util.EnchantUtils;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Самопочинка кирки при добыче руды. */
public class MiningHandler {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        ItemStack tool = player.getMainHandItem();
        if (!player.isCreative() && tool.isDamaged()
                && event.getState().is(Tags.Blocks.ORES)
                && player.hasCorrectToolForDrops(event.getState())
                && EnchantUtils.has(player, EquipmentSlot.MAINHAND, ModEnchantments.AUTO_REPAIR)
                && player.getRandom().nextFloat() < 0.1F) {
            tool.setDamageValue(tool.getDamageValue() - 1);
        }
    }
}
