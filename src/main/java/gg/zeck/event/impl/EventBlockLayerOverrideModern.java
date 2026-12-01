package gg.zeck.event.impl;

import gg.zeck.event.impl.EventBlockLayerOverride;

public class EventBlockLayerOverrideModern
extends EventBlockLayerOverride {
    @Override
    public boolean fire() {
        return super.fire();
    }

    public EventBlockLayerOverrideModern(Object blockHandle) {
        super(blockHandle);
    }
}
