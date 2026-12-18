package com.pvp.lighthitcolor.mixin;

import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(EntityRenderDispatcher.class)
public class HitboxMixin {
    @ModifyArgs(
        method = "renderHitbox",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ShapeRenderer;renderLineBox(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;DDDDDDFFFF)V")
    )
    private static void hideEyeHeightLine(Args args) {
        float r = args.get(8);
        float g = args.get(9);
        float b = args.get(10);
        if (r == 1.0F && g == 0.0F && b == 0.0F) {
            args.set(11, 0.0F);
        }
    }
}
