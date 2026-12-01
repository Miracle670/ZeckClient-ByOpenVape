package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class PositionMoveRotation
extends Wrapper {
    public Vec3 getDeltaMovement() {
        return new Vec3(PositionMoveRotation.zeckInstance.getMappingsMapperCompat().qT.getDeltaMovement(this.I));
    }

    public void setPitch(float pitch) {
        PositionMoveRotation.zeckInstance.getMappingsMapperCompat().qT.setPitch(this.I, pitch);
    }

    public void setYaw(float yaw) {
        PositionMoveRotation.zeckInstance.getMappingsMapperCompat().qT.setYaw(this.I, yaw);
    }

    public Vec3 getPosition() {
        return new Vec3(PositionMoveRotation.zeckInstance.getMappingsMapperCompat().qT.getPosition(this.I));
    }

    public float getPitch() {
        return PositionMoveRotation.zeckInstance.getMappingsMapperCompat().qT.getPitch(this.I);
    }

    public float getYaw() {
        return PositionMoveRotation.zeckInstance.getMappingsMapperCompat().qT.getYaw(this.I);
    }

    public PositionMoveRotation(Object handle) {
        super(handle);
    }
}
