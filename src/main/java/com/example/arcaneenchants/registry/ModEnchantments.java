package com.example.arcaneenchants.registry;

import com.example.arcaneenchants.ArcaneEnchants;
import com.example.arcaneenchants.enchantment.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Регистрация всех зачарований. */
public final class ModEnchantments {
    public static final DeferredRegister<Enchantment> ENCHANTMENTS =
            DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, ArcaneEnchants.MODID);

    public static final RegistryObject<Enchantment> GRAVITATIONAL_STEP =
            ENCHANTMENTS.register("gravitational_step", GravitationalStepEnchantment::new);
    public static final RegistryObject<Enchantment> ECHO_STRIKE =
            ENCHANTMENTS.register("echo_strike", EchoStrikeEnchantment::new);
    public static final RegistryObject<Enchantment> SOLAR_CHARGE =
            ENCHANTMENTS.register("solar_charge", SolarChargeEnchantment::new);
    public static final RegistryObject<Enchantment> ICE_STRIDE =
            ENCHANTMENTS.register("ice_stride", IceStrideEnchantment::new);
    public static final RegistryObject<Enchantment> VAMPIRISM =
            ENCHANTMENTS.register("vampirism", VampirismEnchantment::new);
    public static final RegistryObject<Enchantment> AUTO_REPAIR =
            ENCHANTMENTS.register("auto_repair", AutoRepairEnchantment::new);
    public static final RegistryObject<Enchantment> LIGHTNING_ROD =
            ENCHANTMENTS.register("lightning_rod", LightningRodEnchantment::new);
    public static final RegistryObject<Enchantment> GRASSHOPPER_JUMP =
            ENCHANTMENTS.register("grasshopper_jump", GrasshopperJumpEnchantment::new);
    public static final RegistryObject<Enchantment> HOARD =
            ENCHANTMENTS.register("hoard", HoardEnchantment::new);
    public static final RegistryObject<Enchantment> SOULFIRE =
            ENCHANTMENTS.register("soulfire", SoulfireEnchantment::new);

    private ModEnchantments() {}
}
