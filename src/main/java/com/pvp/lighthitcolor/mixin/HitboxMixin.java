package com.pvp.lighthitcolor.mixin;

import com.pvp.lighthitcolor.Lighthitcolor;
import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import net.minecraft.gizmos.GizmoProperties;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityHitboxDebugRenderer.class)
public class HitboxMixin {

    @Redirect(
        method = "*",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/gizmos/Gizmos;cuboid(Lnet/minecraft/world/phys/AABB;Lnet/minecraft/gizmos/GizmoStyle;Z)Lnet/minecraft/gizmos/GizmoProperties;")
    )
    private GizmoProperties customHitboxBox(AABB aabb, GizmoStyle style, boolean coloredCorner) {
        int originalStroke = style.stroke();
        if (originalStroke == 0xFFFF0000 || originalStroke == -65536) {
            return Gizmos.cuboid(aabb, GizmoStyle.stroke(0x00000000, 0.0F), false);
        }
        GizmoStyle customStyle = GizmoStyle.stroke(Lighthitcolor.hitboxColor, Lighthitcolor.hitboxWidth);
        return Gizmos.cuboid(aabb, customStyle, false);
    }

    @Redirect(
        method = "*",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/gizmos/Gizmos;cuboid(Lnet/minecraft/world/phys/AABB;Lnet/minecraft/gizmos/GizmoStyle;)Lnet/minecraft/gizmos/GizmoProperties;")
    )
    private GizmoProperties customHitboxBoxSimple(AABB aabb, GizmoStyle style) {
        int originalStroke = style.stroke();
        if (originalStroke == 0xFFFF0000 || originalStroke == -65536) {
            return Gizmos.cuboid(aabb, GizmoStyle.stroke(0x00000000, 0.0F));
        }
        GizmoStyle customStyle = GizmoStyle.stroke(Lighthitcolor.hitboxColor, Lighthitcolor.hitboxWidth);
        return Gizmos.cuboid(aabb, customStyle);
    }

    @Redirect(
        method = "*",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/gizmos/Gizmos;arrow(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Lnet/minecraft/gizmos/GizmoProperties;")
    )
    private GizmoProperties hideLookArrowSimple(Vec3 start, Vec3 end, int color) {
        return Gizmos.arrow(start, end, 0x00000000);
    }

    @Redirect(
        method = "*",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/gizmos/Gizmos;arrow(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;IF)Lnet/minecraft/gizmos/GizmoProperties;")
    )
    private GizmoProperties hideLookArrow(Vec3 start, Vec3 end, int color, float width) {
        return Gizmos.arrow(start, end, 0x00000000, 0.0F);
    }

    @Redirect(
        method = "*",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/gizmos/Gizmos;line(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Lnet/minecraft/gizmos/GizmoProperties;")
    )
    private GizmoProperties hideLookLineSimple(Vec3 start, Vec3 end, int color) {
        return Gizmos.line(start, end, 0x00000000);
    }

    @Redirect(
        method = "*",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/gizmos/Gizmos;line(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;IF)Lnet/minecraft/gizmos/GizmoProperties;")
    )
    private GizmoProperties hideLookLine(Vec3 start, Vec3 end, int color, float width) {
        return Gizmos.line(start, end, 0x00000000, 0.0F);
    }
}
