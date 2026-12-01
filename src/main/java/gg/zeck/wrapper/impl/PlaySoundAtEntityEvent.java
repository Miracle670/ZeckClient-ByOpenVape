package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class PlaySoundAtEntityEvent
extends Wrapper {
    public PlaySoundAtEntityEvent(Object object) {
        super(object);
    }

    public String getName() {
        return PlaySoundAtEntityEvent.zeckInstance.getMappingsMapperCompat().C5.Z(this.I);
    }
}

