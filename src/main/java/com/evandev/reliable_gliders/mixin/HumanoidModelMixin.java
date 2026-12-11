package com.evandev.reliable_gliders.mixin;

import com.evandev.reliable_gliders.client.GliderPose;
import net.minecraft.client.model.HumanoidModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=26.1 {
/*import com.evandev.reliable_gliders.api.GliderStateAccess;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
*///?} else {
import com.evandev.reliable_gliders.api.GlidingState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
//?}

//? if >=26.1 {
/*@Mixin(HumanoidModel.class)
public class HumanoidModelMixin<T extends HumanoidRenderState> {

    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At("TAIL"))
    private void reliableGliders$setupGliderAnim(T state, CallbackInfo ci) {
        GliderStateAccess access = (GliderStateAccess) state;
        if (access.reliableGliders$isGliding()) {
            GliderPose.apply((HumanoidModel<?>) (Object) this, state.ageInTicks, access.reliableGliders$getGripArm(), access.reliableGliders$isTwoHanded());
        }
    }
*///?} else {
@Mixin(HumanoidModel.class)
public class HumanoidModelMixin<T extends LivingEntity> {

    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    private void reliableGliders$setupGliderAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        if (entity instanceof Player player && GlidingState.isGliding(player)) {
            GliderPose.apply((HumanoidModel<?>) (Object) this, ageInTicks, GlidingState.getGripArm(player), GlidingState.isTwoHanded(player));
        }
    }
//?}
}
