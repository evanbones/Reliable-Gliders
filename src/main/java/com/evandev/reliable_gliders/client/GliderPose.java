package com.evandev.reliable_gliders.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.HumanoidArm;

public class GliderPose {

    public static void apply(HumanoidModel<?> model, float ageInTicks, HumanoidArm gripArm, boolean twoHanded) {
        if (twoHanded || gripArm == HumanoidArm.RIGHT) {
            raise(model.rightArm);
        }
        if (twoHanded || gripArm == HumanoidArm.LEFT) {
            raise(model.leftArm);
        }

        float legSway = (float) Math.sin(ageInTicks * 0.1F) * 0.1F;

        model.rightLeg.xRot = 0.1F + legSway;
        model.leftLeg.xRot = 0.1F - legSway;

        model.rightLeg.yRot = 0;
        model.leftLeg.yRot = 0;
        model.rightLeg.zRot = 0;
        model.leftLeg.zRot = 0;
    }

    private static void raise(ModelPart arm) {
        arm.xRot = (float) Math.PI;
        arm.yRot = 0;
        arm.zRot = 0;
    }
}
