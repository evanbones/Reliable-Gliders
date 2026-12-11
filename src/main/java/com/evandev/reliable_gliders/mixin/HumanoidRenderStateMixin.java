package com.evandev.reliable_gliders.mixin;

//? if >=26.1 {
/*import com.evandev.reliable_gliders.api.GliderStateAccess;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(HumanoidRenderState.class)
public class HumanoidRenderStateMixin implements GliderStateAccess {
    @Unique
    private boolean reliableGliders$isGliding;
    @Unique
    private HumanoidArm reliableGliders$gripArm = HumanoidArm.RIGHT;
    @Unique
    private boolean reliableGliders$twoHanded = true;

    @Override
    public boolean reliableGliders$isGliding() {
        return this.reliableGliders$isGliding;
    }

    @Override
    public void reliableGliders$setGliding(boolean gliding) {
        this.reliableGliders$isGliding = gliding;
    }

    @Override
    public HumanoidArm reliableGliders$getGripArm() {
        return this.reliableGliders$gripArm;
    }

    @Override
    public void reliableGliders$setGripArm(HumanoidArm arm) {
        this.reliableGliders$gripArm = arm;
    }

    @Override
    public boolean reliableGliders$isTwoHanded() {
        return this.reliableGliders$twoHanded;
    }

    @Override
    public void reliableGliders$setTwoHanded(boolean twoHanded) {
        this.reliableGliders$twoHanded = twoHanded;
    }
}
*///?}
