package com.pvp.lighthitcolor.mixin;

import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class ScoreboardMixin {

    @Inject(method = "displayScoreboardSidebar*", at = @At("HEAD"), cancellable = true)
    private void hideScoreboardSidebar(CallbackInfo ci) {
        ci.cancel();
    }
}
