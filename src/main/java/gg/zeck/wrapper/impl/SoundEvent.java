package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class SoundEvent
extends Wrapper {
    public SoundEvent(Object object) {
        super(object);
    }

    public ResourceLocation V() {
        return new ResourceLocation(SoundEvent.zeckInstance.getMappingsMapperCompat().Cb.getName(this.I));
    }
}
