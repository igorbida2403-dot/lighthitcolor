package com.pvp.lighthitcolor.mixin;

import com.pvp.lighthitcolor.Lighthitcolor;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(OverlayTexture.class)
public class OverlayTextureMixin {
    @ModifyArg(
        method = "<init>",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/NativeImage;setPixel(III)V"),
        index = 2
    )
    private int replaceHurtOverlayColor(int originalColor) {
        if (originalColor == -1291911168) {
            return Lighthitcolor.hitTintColor;
        }
        return originalColor;
    }
}
