package gg.zeck.event.impl;

import gg.zeck.event.impl.EventStep;

public class EventStepSnapshot
extends EventStep {
    public EventStepSnapshot(Object entityHandle) {
        super(entityHandle);
        EventStep.storeOriginalStepHeight(this.getEntity().u());
    }
}
