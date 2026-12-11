package com.evandev.reliable_gliders.mixin;

//? if <26.1 {
import com.evandev.reliable_gliders.client.HeldGliderRender;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "dev.tr7zw.notenoughanimations.animations.held.OffhandHidingAnimation", remap = false)
public class NeaOffhandHidingMixin {

    @ModifyReturnValue(method = "applyAnimation", at = @At("RETURN"), require = 0)
    private boolean reliableGliders$keepGlider(boolean hide) {
        return hide && !HeldGliderRender.active;
    }
}
//?}
