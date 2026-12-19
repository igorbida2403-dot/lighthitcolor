package com.pvp.lighthitcolor.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import com.pvp.lighthitcolor.Lighthitcolor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(OverlayTexture.class)
public class OverlayTextureMixin {

    @Shadow
    @Final
    private DynamicTexture texture;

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

    @Unique
    public static void reloadOverlayTexture() {
        try {
            OverlayTexture overlay = Minecraft.getInstance().gameRenderer.overlayTexture();
            ((OverlayTextureMixin) (Object) overlay).updatePixels();
        } catch (Exception ignored) {
        }
    }

    @Unique
    private void updatePixels() {
        NativeImage nativeImage = this.texture.getPixels();
        if (nativeImage == null) return;
        for (int i = 0; i < 16; ++i) {
            for (int j = 0; j < 16; ++j) {
                if (i < 8) {
                    nativeImage.setPixel(j, i, Lighthitcolor.hitTintColor);
                }
            }
        }
        this.texture.upload();
    }
}
