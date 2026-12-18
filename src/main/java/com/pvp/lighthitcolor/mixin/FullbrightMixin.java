package com.pvp.lighthitcolor.mixin;

import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightTexture.class)
public class FullbrightMixin {
    @Inject(method = "getBrightness*", at = @At("HEAD"), cancellable = true)
    private static void fullBright(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(1.0F);
    }
}
