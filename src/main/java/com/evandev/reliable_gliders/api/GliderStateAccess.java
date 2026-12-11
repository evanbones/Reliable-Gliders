package com.evandev.reliable_gliders.api;

import net.minecraft.world.entity.HumanoidArm;

public interface GliderStateAccess {
    boolean reliableGliders$isGliding();

    void reliableGliders$setGliding(boolean gliding);

    HumanoidArm reliableGliders$getGripArm();

    void reliableGliders$setGripArm(HumanoidArm arm);

    boolean reliableGliders$isTwoHanded();

    void reliableGliders$setTwoHanded(boolean twoHanded);
}
