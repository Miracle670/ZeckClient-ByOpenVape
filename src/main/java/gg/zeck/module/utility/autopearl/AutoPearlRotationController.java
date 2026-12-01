package gg.zeck.module.utility.autopearl;

import gg.zeck.module.utility.AutoPearl;
import gg.zeck.rotation.AdaptiveRotationController;

public class AutoPearlRotationController
extends AdaptiveRotationController {
    final Float pitch;
    final AutoPearl module;

    public AutoPearlRotationController(AutoPearl autoPearl, Float pitch) {
        this.module = autoPearl;
        this.pitch = pitch;
    }

    @Override
    public void setTargetRotation(float yaw, float pitch) {
        super.setTargetRotation(yaw, this.pitch.floatValue());
    }
}
