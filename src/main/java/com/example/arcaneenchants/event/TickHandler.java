package com.example.arcaneenchants.event;

import com.example.arcaneenchants.registry.ModEnchantments;
import com.example.arcaneenchants.util.EnchantUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Зачарования, работающие каждый тик. */
public class TickHandler {
    private static final String WALL_TICKS = "arcane_wall_ticks";
    private static final String ELYTRA_DAMAGE = "arcane_elytra_damage";

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.isSpectator()) return;

        wallStick(player);
        hoard(player);
        if (!player.level().isClientSide()) {
            solarCharge(player);
            iceStride(player);
        }
    }

    /** Прилипание к стене: до 5 секунд, запас восстанавливается на земле. */
    private void wallStick(Player player) {
        CompoundTag data = player.getPersistentData();
        if (player.onGround()) {
            data.putInt(WALL_TICKS, 0);
            return;
        }
        if (!player.isShiftKeyDown() || player.getAbilities().flying || player.isFallFlying()
                || player.isInWater() || data.getInt(WALL_TICKS) >= 100
                || !EnchantUtils.has(player, EquipmentSlot.FEET, ModEnchantments.GRAVITATIONAL_STEP)
                || !touchesWall(player)) return;

        data.putInt(WALL_TICKS, data.getInt(WALL_TICKS) + 1);
        player.setDeltaMovement(Vec3.ZERO);
        player.fallDistance = 0.0F;
    }

    private boolean touchesWall(Player player) {
        Vec3 from = player.position().add(0, 0.5, 0);
        double reach = player.getBbWidth() / 2 + 0.05;
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            Vec3 to = from.add(dir.getStepX() * reach, 0, dir.getStepZ() * reach);
            if (player.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER,
                    ClipContext.Fluid.NONE, player)).getType() == HitResult.Type.BLOCK) return true;
        }
        return false;
    }

    private void solarCharge(Player player) {
        if (player.tickCount % 200 != 0) return;
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        Level level = player.level();
        if (chest.isDamaged() && level.isDay() && level.canSeeSky(player.blockPosition().above())
                && EnchantUtils.has(player, EquipmentSlot.CHEST, ModEnchantments.SOLAR_CHARGE)) {
            chest.setDamageValue(chest.getDamageValue() - 1);
        }
    }

    /** Подмороженный лёд (как у «Ледохода») тает сам. */
    private void iceStride(Player player) {
        if (!player.onGround() || player.isPassenger()
                || !EnchantUtils.has(player, EquipmentSlot.FEET, ModEnchantments.ICE_STRIDE)) return;
        Level level = player.level();
        BlockPos center = player.blockPosition().below();
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-2, 0, -2), center.offset(2, 0, 2))) {
            if (level.getBlockState(pos) == Blocks.WATER.defaultBlockState()
                    && level.isEmptyBlock(pos.above())) {
                level.setBlockAndUpdate(pos, Blocks.FROSTED_ICE.defaultBlockState());
                level.scheduleTick(pos.immutable(), Blocks.FROSTED_ICE, 60 + level.random.nextInt(60));
            }
        }
    }

    /** Экономия прочности элитр и +10% скорости. */
    private void hoard(Player player) {
        CompoundTag data = player.getPersistentData();
        ItemStack elytra = player.getItemBySlot(EquipmentSlot.CHEST);
        if (!player.isFallFlying()
                || !EnchantUtils.has(player, EquipmentSlot.CHEST, ModEnchantments.HOARD)) {
            data.remove(ELYTRA_DAMAGE);
            return;
        }
        if (player.level().isClientSide()) {
            // Движением управляет клиент; смещаем, не накапливая скорость
            if (player.isLocalPlayer()) {
                player.move(MoverType.SELF, player.getDeltaMovement().scale(0.1));
            }
            return;
        }
        int now = elytra.getDamageValue();
        if (data.contains(ELYTRA_DAMAGE) && now > data.getInt(ELYTRA_DAMAGE)
                && player.getRandom().nextFloat() < 0.15F) {
            now = data.getInt(ELYTRA_DAMAGE);
            elytra.setDamageValue(now);
        }
        data.putInt(ELYTRA_DAMAGE, now);
    }
}
