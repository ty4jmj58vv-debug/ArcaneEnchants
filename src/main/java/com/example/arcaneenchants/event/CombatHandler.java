package com.example.arcaneenchants.event;

import com.example.arcaneenchants.effect.ModEffects;
import com.example.arcaneenchants.registry.ModEnchantments;
import com.example.arcaneenchants.util.EnchantUtils;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Боевые зачарования. */
public class CombatHandler {
    private static final String SOUL_ARROW = "arcane_soulfire";
    private static final String ECHO_TIME = "arcane_echo_time";
    private boolean echoing; // защита от рекурсии

    /** Помечаем стрелу в момент выстрела, чтобы смена предмета не влияла. */
    @SubscribeEvent
    public void onArrowSpawn(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || event.loadedFromDisk()) return;
        if (!(event.getEntity() instanceof AbstractArrow arrow)
                || !(arrow.getOwner() instanceof LivingEntity owner)) return;
        ItemStack bow = owner.getMainHandItem().getItem() instanceof BowItem
                ? owner.getMainHandItem() : owner.getOffhandItem();
        if (bow.getItem() instanceof BowItem && EnchantmentHelper.getItemEnchantmentLevel(
                ModEnchantments.SOULFIRE.get(), bow) > 0) {
            arrow.getPersistentData().putBoolean(SOUL_ARROW, true);
        }
    }

    /** Эхо-удар, пламя душ, громоотвод. */
    @SubscribeEvent
    public void onHurt(LivingHurtEvent event) {
        LivingEntity target = event.getEntity();
        if (target.level().isClientSide()) return;

        Entity direct = event.getSource().getDirectEntity();
        if (direct instanceof AbstractArrow arrow && arrow.getPersistentData().getBoolean(SOUL_ARROW)) {
            target.addEffect(new MobEffectInstance(ModEffects.SOUL_BURN.get(), 100), arrow.getOwner());
        }

        if (!echoing && event.getSource().is(DamageTypes.PLAYER_ATTACK) && direct instanceof Player player
                && EnchantUtils.has(player, EquipmentSlot.MAINHAND, ModEnchantments.ECHO_STRIKE)) {
            echo(player, target, event.getAmount() * 0.3F);
        }

        if (target instanceof ServerPlayer player
                && event.getSource().getEntity() instanceof LivingEntity attacker
                && attacker != player
                && EnchantUtils.has(player, EquipmentSlot.CHEST, ModEnchantments.LIGHTNING_ROD)) {
            strike(player, attacker);
        }
    }

    private void echo(Player player, LivingEntity target, float damage) {
        // Не чаще раза за тик, иначе размашистый удар даст несколько эхо
        long now = player.level().getGameTime();
        if (player.getPersistentData().getLong(ECHO_TIME) == now) return;
        player.getPersistentData().putLong(ECHO_TIME, now);

        echoing = true;
        try {
            for (Mob mob : target.level().getEntitiesOfClass(Mob.class, target.getBoundingBox().inflate(4.0),
                    m -> m != target && m.isAlive() && m.distanceTo(target) <= 4.0F
                            && !(m instanceof TamableAnimal pet && pet.isOwnedBy(player)))) {
                mob.hurt(player.damageSources().playerAttack(player), damage);
            }
        } finally {
            echoing = false;
        }
    }

    private void strike(ServerPlayer player, LivingEntity attacker) {
        ServerLevel level = player.serverLevel();
        if (!level.isThundering() || !level.canSeeSky(attacker.blockPosition())
                || level.random.nextFloat() >= 0.2F) return;
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt == null) return;
        bolt.moveTo(Vec3.atBottomCenterOf(attacker.blockPosition()));
        bolt.setCause(player);
        level.addFreshEntity(bolt);
    }

    /** Владелец громоотвода не получает урон от молний. */
    @SubscribeEvent
    public void onAttack(LivingAttackEvent event) {
        if (event.getSource().is(DamageTypes.LIGHTNING_BOLT)
                && EnchantUtils.has(event.getEntity(), EquipmentSlot.CHEST, ModEnchantments.LIGHTNING_ROD)) {
            event.setCanceled(true);
        }
    }

    /** Вампиризм считается от финального урона (после брони). */
    @SubscribeEvent
    public void onDamage(LivingDamageEvent event) {
        if (event.getSource().is(DamageTypes.PLAYER_ATTACK)
                && event.getSource().getDirectEntity() instanceof Player player
                && !player.level().isClientSide()) {
            int lvl = EnchantUtils.level(player, EquipmentSlot.MAINHAND, ModEnchantments.VAMPIRISM);
            if (lvl > 0) {
                float dealt = Math.min(event.getAmount(), event.getEntity().getHealth());
                player.heal(dealt * (lvl == 1 ? 0.05F : 0.08F));
            }
        }
    }
}
