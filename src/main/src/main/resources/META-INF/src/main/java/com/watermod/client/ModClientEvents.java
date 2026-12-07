package com.watermod.client;

import com.watermod.network.PacketHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

public class ModClientEvents {
    
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        
        if (player == null) return;
        
        // 检查 V 键：切换水形态
        while (ModKeyBindings.KEY_WATER_FORM.consumeClick()) {
            PacketHandler.sendWaterFormTogglePacket();
        }
        
        // 检查 B 键：附身准星指向的玩家
        while (ModKeyBindings.KEY_POSSESS.consumeClick()) {
            var hitResult = minecraft.hitResult;
            if (hitResult != null && hitResult.getType() == net.minecraft.world.phys.HitResult.Type.ENTITY) {
                var entityHitResult = (EntityHitResult) hitResult;
                var entity = entityHitResult.getEntity();
                if (entity instanceof Player targetPlayer) {
                    if (!targetPlayer.getUUID().equals(player.getUUID())) {
                        PacketHandler.sendPossessPacket(targetPlayer.getUUID());
                    }
                }
            }
        }
        
        // 检查 N 键：停止附身
        while (ModKeyBindings.KEY_UNPOSSESS.consumeClick
