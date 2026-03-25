package com.pulse.leavemycamera.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.pulse.leavemycamera.client.config.ClientConfig;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    @ModifyConstant(method = "tickFov", constant = @Constant(floatValue = 1.5F))
    private float increaaseFloatValue(float constant) {
        return 2.0F;
    }


    @Inject(at = @At("HEAD"), method = "bobView", cancellable = true)
    private void bobView(PoseStack poseStack, float f, CallbackInfo info) {
        if (ClientConfig.detached) {
            info.cancel();
        }
    }

}