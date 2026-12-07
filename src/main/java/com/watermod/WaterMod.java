package com.watermod;

import com.watermod.client.ModClientEvents;
import com.watermod.client.ModKeyBindings;
import com.watermod.network.PacketHandler;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import com.watermod.events.ModEvents;
import com.watermod.capabilities.ModCapabilities;

@Mod(WaterMod.MOD_ID)
public class WaterMod {
    public static final String MOD_ID = "watermod";

    public WaterMod(IEventBus modEventBus) {
        ModCapabilities.ATTACHMENT_TYPES.register(modEventBus);
        modEventBus.addListener(ModEvents::onRegisterCapabilities);
        NeoForge.EVENT_BUS.addListener(ModEvents::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(ModEvents::onServerChat);
        modEventBus.addListener(this::onClientSetup);
    }
    
    private void onClientSetup(FMLClientSetupEvent event) {
        ModKeyBindings.register();
        PacketHandler.registerPackets();
        NeoForge.EVENT_BUS.register(ModClientEvents.class);
    }
}
