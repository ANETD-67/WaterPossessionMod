package com.watermod.network;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.network.registration.NetworkRegistry;

public class PacketHandler {
    
    public static void registerPackets() {
        PayloadRegistrar registrar = NetworkRegistry.of("watermod");
        
        // 注册切换水形态的数据包
        registrar.playToServer(
            WaterFormTogglePacket.TYPE,
            WaterFormTogglePacket.STREAM_CODEC,
            WaterFormTogglePacket::handle
        );
        
        // 注册附身的数据包
        registrar.playToServer(
            PossessPacket.TYPE,
            PossessPacket.STREAM_CODEC,
            PossessPacket::handle
        );
        
        // 注册解除附身的数据包
        registrar.playToServer(
            UnpossessPacket.TYPE,
            UnpossessPacket.STREAM_CODEC,
            UnpossessPacket::handle
        );
    }
}
