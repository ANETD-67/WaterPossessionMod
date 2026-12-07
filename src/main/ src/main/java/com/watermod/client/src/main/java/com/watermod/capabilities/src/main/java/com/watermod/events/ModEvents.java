package com.watermod.events;
import com.watermod.capabilities.ModCapabilities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AttachCapabilitiesEvent;
import net.minecraft.world.entity.player.Player;
@EventBusSubscriber(modid = "watermod")
public class ModEvents {
    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Player> event) {
        if (!event.getObject().getData(ModCapabilities.WATER_POSSESSION_DATA).isPresent()) {
            event.addAttachment(ModCapabilities.WATER_POSSESSION_DATA.get(), new com.watermod.capabilities.WaterPossessionData());
        }
    }
}
