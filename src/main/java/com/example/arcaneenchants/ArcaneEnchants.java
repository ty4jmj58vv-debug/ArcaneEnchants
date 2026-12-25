package com.example.arcaneenchants;

import com.example.arcaneenchants.effect.ModEffects;
import com.example.arcaneenchants.event.*;
import com.example.arcaneenchants.registry.ModEnchantments;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/** Главный класс мода. */
@Mod(ArcaneEnchants.MODID)
public class ArcaneEnchants {
    public static final String MODID = "arcaneenchants";

    public ArcaneEnchants() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEnchantments.ENCHANTMENTS.register(bus);
        ModEffects.EFFECTS.register(bus);

        MinecraftForge.EVENT_BUS.register(new CombatHandler());
        MinecraftForge.EVENT_BUS.register(new TickHandler());
        MinecraftForge.EVENT_BUS.register(new MovementHandler());
        MinecraftForge.EVENT_BUS.register(new MiningHandler());
    }
}
