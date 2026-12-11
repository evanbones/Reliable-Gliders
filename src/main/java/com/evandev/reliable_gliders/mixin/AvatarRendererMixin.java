package com.evandev.reliable_gliders.mixin;

//? if >=26.1 {
/*import com.evandev.reliable_gliders.Constants;
import com.evandev.reliable_gliders.api.GliderStateAccess;
import com.evandev.reliable_gliders.api.GlidingState;
import com.evandev.reliable_gliders.registry.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("RETURN"))
    private void reliableGliders$extractGliding(Avatar entity, AvatarRenderState state, float partialTicks, CallbackInfo ci) {
        if (entity instanceof Player player) {
            GliderStateAccess access = (GliderStateAccess) state;
            boolean gliding = GlidingState.isGliding(player);
            access.reliableGliders$setGliding(gliding);

            if (gliding) {
                access.reliableGliders$setGripArm(GlidingState.getGripArm(player));
                access.reliableGliders$setTwoHanded(GlidingState.isTwoHanded(player));
                boolean holdingGlider = player.getMainHandItem().is(ModItems.GLIDER) || player.getOffhandItem().is(ModItems.GLIDER);

                if (!holdingGlider) {
                    ItemStack gliderStack = GlidingState.getGliderStack(player);
                    if (gliderStack.isEmpty()) {
                        gliderStack = new ItemStack(ModItems.GLIDER);
                    }

                    boolean mainHandEmpty = player.getMainHandItem().isEmpty();
                    HumanoidArm arm = mainHandEmpty ? state.mainArm : state.mainArm.getOpposite();
                    if (mainHandEmpty) {
                        (arm == HumanoidArm.RIGHT ? state.leftHandItemState : state.rightHandItemState).clear();
                    }

                    ResourceLocation modelId = Constants.id("glider_active");
                    Minecraft.getInstance().getModelManager().getItemModel(modelId).update(
                            arm == HumanoidArm.RIGHT ? state.rightHandItemState : state.leftHandItemState,
                            gliderStack,
                            Minecraft.getInstance().getItemModelResolver(),
                            arm == HumanoidArm.RIGHT ? ItemDisplayContext.THIRD_PERSON_RIGHT_HAND : ItemDisplayContext.THIRD_PERSON_LEFT_HAND,
                            player.level() instanceof ClientLevel cl ? cl : null,
                            player,
                            0
                    );
                }
            }
        }
    }
}
*///?}
