package com.example.arcaneenchants.effect;

import com.example.arcaneenchants.ArcaneEnchants;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Регистрация эффектов. */
public final class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, ArcaneEnchants.MODID);

    public static final RegistryObject<MobEffect> SOUL_BURN =
            EFFECTS.register("soul_burn", SoulBurnEffect::new);

    private ModEffects() {}
}
