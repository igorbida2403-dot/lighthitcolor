package com.pvp.lighthitcolor.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class TotemMixin {
    @Inject(
        method = "renderItemActivationAnimation",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V", shift = At.Shift.AFTER)
    )
    private void shrinkTotemAnimation(PoseStack poseStack, float partialTicks, CallbackInfo ci) {
        poseStack.scale(0.45F, 0.45F, 0.45F);
    }
}
