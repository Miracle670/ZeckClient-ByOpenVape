package gg.zeck.module.blatant.clutch;

import gg.zeck.rotation.FixedRotationController;
import gg.zeck.rotation.PlayerMouseRotationApplier;
import gg.zeck.rotation.RotationAngles;
import gg.zeck.wrapper.impl.EntityPlayer;

public class EntityFixedRotationController
extends FixedRotationController {
    private final EntityPlayer player;

    public EntityFixedRotationController(RotationAngles rotationAngles, EntityPlayer player) {
        super(rotationAngles);
        this.player = player;
    }

    @Override
    public void applyMouseDelta(float deltaX, float deltaY) {
        PlayerMouseRotationApplier.applyMouseDelta(this.player, deltaX, deltaY);
    }

    @Override
    public float getCurrentPitch() {
        return this.player.V();
    }

    @Override
    public float getCurrentYaw() {
        return this.player.J();
    }
}
