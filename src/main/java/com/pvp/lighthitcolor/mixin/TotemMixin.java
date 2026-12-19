package com.pvp.lighthitcolor.mixin;

import com.pvp.lighthitcolor.Lighthitcolor;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class TotemMixin {

    @Inject(method = "renderItemActivationAnimation*", at = @At("HEAD"), cancellable = true)
    private void onTotemRenderStart(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        float scale = Lighthitcolor.totemScale;
        if (scale <= 0.001F) {
            ci.cancel();
            return;
        }
        if (scale != 1.0F) {
            float centerX = graphics.guiWidth() / 2.0F;
            float centerY = graphics.guiHeight() / 2.0F;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(scale, scale);
            graphics.pose().translate(-centerX, -centerY);
        }
    }

    @Inject(method = "renderItemActivationAnimation*", at = @At("RETURN"))
    private void onTotemRenderEnd(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        float scale = Lighthitcolor.totemScale;
        if (scale > 0.001F && scale != 1.0F) {
            graphics.pose().popMatrix();
        }
    }
}
