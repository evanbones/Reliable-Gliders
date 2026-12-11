package com.evandev.reliable_gliders.mixin;

//? if <26.1 {
import com.evandev.reliable_gliders.api.GlidingState;
import com.evandev.reliable_gliders.client.GliderPose;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {

    @WrapOperation(method = "render*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;setupAnim(Lnet/minecraft/world/entity/Entity;FFFFF)V"))
    private void reliableGliders$keepGliderGrip(EntityModel<Entity> model, Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, Operation<Void> original) {
        original.call(model, entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        if (model instanceof HumanoidModel<?> humanoid && entity instanceof Player player && GlidingState.isGliding(player)) {
            GliderPose.apply(humanoid, ageInTicks, GlidingState.getGripArm(player), GlidingState.isTwoHanded(player));
            if (model instanceof PlayerModel<?> playerModel) {
                playerModel.leftSleeve.copyFrom(playerModel.leftArm);
                playerModel.rightSleeve.copyFrom(playerModel.rightArm);
            }
        }
    }
}
//?}
