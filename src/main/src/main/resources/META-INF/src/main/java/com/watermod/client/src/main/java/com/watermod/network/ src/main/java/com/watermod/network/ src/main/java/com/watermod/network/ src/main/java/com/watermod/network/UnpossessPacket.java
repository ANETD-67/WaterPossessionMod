package com.watermod.network;

import com.watermod.capabilities.ModCapabilities;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record UnpossessPacket() implements CustomPacketPayload {
    public static final Type<UnpossessPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("watermod", "unpossess"));
    public static final StreamCodec<RegistryFriendlyByteBuf, UnpossessPacket> STREAM_CODEC = StreamCodec.unit(new UnpossessPacket());

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void handle(UnpossessPacket packet, IPayloadContext context) {
        if (context.player() instanceof ServerPlayer serverPlayer) {
            var data = serverPlayer.getData(ModCapabilities.WATER_POSSESSION_DATA);
            data.setPossessing(false);
            data.setPossessedPlayerUUID("");
            data.setWaterForm(false);
            serverPlayer.setInvisible(false);
        }
    }
}
