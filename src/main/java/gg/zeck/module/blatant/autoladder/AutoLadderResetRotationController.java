package gg.zeck.module.blatant.autoladder;

import gg.zeck.module.blatant.AutoLadder;
import gg.zeck.rotation.ThresholdFixedRotationController;
import gg.zeck.wrapper.impl.EntityPlayerSP;

public final class AutoLadderResetRotationController extends ThresholdFixedRotationController {
    private final AutoLadder autoLadder;

    public AutoLadderResetRotationController(AutoLadder autoLadder, EntityPlayerSP player,
                                             float yawDelta, float pitchDelta) {
        super(player, yawDelta, pitchDelta);
        this.autoLadder = autoLadder;
    }

    @Override
    public void setComplete(boolean complete) {
        super.setComplete(complete);
        if (complete) {
            this.autoLadder.onRotationResetComplete(this);
        }
    }
}
