package com.pvp.lighthitcolor.mixin;

import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Options.class)
public class FullbrightMixin {

    @Shadow
    @Final
    private OptionInstance<Double> gamma;

    @Inject(method = "gamma", at = @At("HEAD"), cancellable = true)
    private void forceMaxGamma(CallbackInfoReturnable<OptionInstance<Double>> cir) {
        if (this.gamma != null && this.gamma.get() < 15.0D) {
            this.gamma.set(15.0D);
        }
    }
}
