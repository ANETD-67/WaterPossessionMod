package com.watermod.capabilities;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import java.util.function.Supplier;

public class ModCapabilities {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, "watermod");
    
    public static final Supplier<AttachmentType<WaterPossessionData>> WATER_POSSESSION_DATA = 
        ATTACHMENT_TYPES.register("water_possession_data", () -> AttachmentType.serializable(() -> new WaterPossessionData()).build());
}
