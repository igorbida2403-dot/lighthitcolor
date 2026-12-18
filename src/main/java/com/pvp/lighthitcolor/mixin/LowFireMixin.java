package com.pvp.lighthitcolor.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ScreenEffectRenderer.class)
public class LowFireMixin {
    @Redirect(
        method = "renderFire",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V")
    )
    private static void lowerFireOverlay(PoseStack poseStack, float x, float y, float z) {
        poseStack.translate(x, y - 0.35F, z);
    }
}
