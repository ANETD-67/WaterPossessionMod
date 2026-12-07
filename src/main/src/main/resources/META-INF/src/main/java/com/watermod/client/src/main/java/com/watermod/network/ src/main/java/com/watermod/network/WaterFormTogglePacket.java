package com.watermod.network;

import com.watermod.capabilities.ModCapabilities;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record WaterFormTogglePacket() implements CustomPacketPayload {
    public static final Type<WaterFormTogglePacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("watermod", "water_form"));
    public static final StreamCodec<RegistryFriendlyByteBuf, WaterFormTogglePacket> STREAM_CODEC = StreamCodec.unit(new WaterFormTogglePacket());

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void handle(WaterFormTogglePacket packet, IPayloadContext context) {
        context.player().getData(ModCapabilities.WATER_POSSESSION_DATA).ifPresent(data -> {
            boolean newState = !data.isWaterForm();
            data.setWaterForm(newState);
            context.player().setInvisible(newState);
        });
    }
}
