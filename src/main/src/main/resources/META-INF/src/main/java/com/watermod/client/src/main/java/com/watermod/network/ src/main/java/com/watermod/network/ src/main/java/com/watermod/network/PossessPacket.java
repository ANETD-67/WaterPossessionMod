package com.watermod.network;

import com.watermod.capabilities.ModCapabilities;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import java.util.UUID;

public record PossessPacket(UUID targetUUID) implements CustomPacketPayload {
    public static final Type<PossessPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("watermod", "possess"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PossessPacket> STREAM_CODEC = StreamCodec.composed(
        ByteBufCodecs::uuidCodec, PossessPacket::targetUUID, PossessPacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void handle(PossessPacket packet, IPayloadContext context) {
        if (context.player() instanceof ServerPlayer serverPlayer) {
            var target = serverPlayer.getServer().getPlayerList().getPlayer(packet.targetUUID);
            if (target != null) {
                var data = serverPlayer.getData(ModCapabilities.WATER_POSSESSION_DATA);
                data.setPossessing(true);
                data.setPossessedPlayerUUID(packet.targetUUID.toString());
                data.setWaterForm(true);
                serverPlayer.setInvisible(true);
            }
        }
    }
}
