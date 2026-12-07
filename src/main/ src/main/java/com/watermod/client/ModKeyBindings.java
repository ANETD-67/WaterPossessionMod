package com.watermod.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class ModKeyBindings {
    // V 键：切换水形态
    public static final KeyMapping KEY_WATER_FORM = new KeyMapping(
        "key.watermod.waterform", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, "key.categories.watermod"
    );
    
    // B 键：附身玩家
    public static final KeyMapping KEY_POSSESS = new KeyMapping(
        "key.watermod.possess", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_B, "key.categories.watermod"
    );
    
    // N 键：停止附身
    public static final KeyMapping KEY_UNPOSSESS = new KeyMapping(
        "key.watermod.unpossess", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_N, "key.categories.watermod"
    );
    
    public static void register() {
        // 注册逻辑由 NeoForge 自动处理
    }
}
