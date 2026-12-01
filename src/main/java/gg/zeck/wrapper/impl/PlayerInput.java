package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MPlayerInput;
import gg.zeck.wrapper.Wrapper;

public class PlayerInput
extends Wrapper {
    public PlayerInput(Object handle) {
        super(handle);
    }

    public void setForwardImpulse(float forwardImpulse) {
        MPlayerInput.setY(PlayerInput.zeckInstance.getMappingsMapperCompat().playerInputVector, this.I, forwardImpulse);
    }

    public float getForwardImpulse() {
        return MPlayerInput.getY(PlayerInput.zeckInstance.getMappingsMapperCompat().playerInputVector, this.I);
    }

    public float getLeftImpulse() {
        return MPlayerInput.getX(PlayerInput.zeckInstance.getMappingsMapperCompat().playerInputVector, this.I);
    }

    public void setLeftImpulse(float leftImpulse) {
        MPlayerInput.setX(PlayerInput.zeckInstance.getMappingsMapperCompat().playerInputVector, this.I, leftImpulse);
    }
}
