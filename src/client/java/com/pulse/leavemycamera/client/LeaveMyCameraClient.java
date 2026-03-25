package com.pulse.leavemycamera.client;

import net.fabricmc.api.ClientModInitializer;
import com.pulse.leavemycamera.client.config.ClientConfig;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LeaveMyCameraClient implements ClientModInitializer {

    public static final String MODID = "leavemycamera";

    public static KeyEvents KEY_EVENTS;
    public static KeyMapping DETACH_CAMERA;

    @Override
    public void onInitializeClient() {
        KEY_EVENTS = new KeyEvents();

        DETACH_CAMERA = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.leavemycamera.detach_camera", InputConstants.UNKNOWN.getValue(), "key.categories.leavemycamera"));
    }
}
