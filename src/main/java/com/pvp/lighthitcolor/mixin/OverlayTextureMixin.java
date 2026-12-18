package com.pvp.lighthitcolor.mixin;

import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(OverlayTexture.class)
public class OverlayTextureMixin {
    private static final int HIT_TINT_COLOR = 0x6BFF4D79;

    @ModifyArg(
        method = "<init>",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/NativeImage;setPixel(III)V"),
        index = 2
    )
    private int replaceHurtOverlayColor(int originalColor) {
        if (originalColor == -1291911168) {
            return HIT_TINT_COLOR;
        }
        return originalColor;
    }
}
