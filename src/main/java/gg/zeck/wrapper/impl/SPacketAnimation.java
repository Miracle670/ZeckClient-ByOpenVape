package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class SPacketAnimation
extends Wrapper {
    public int getEntityId() {
        return SPacketAnimation.zeckInstance.getMappingsMapperCompat().DF.getEntityId(this.I);
    }

    public int getAnimationType() {
        return SPacketAnimation.zeckInstance.getMappingsMapperCompat().DF.getAnimationType(this.I);
    }

    public SPacketAnimation(Object handle) {
        super(handle);
    }
}
