package gg.zeck.event.impl;

import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;

public class EventRenderFirstPersonItemBase
extends Event {
    public final float swingProgress;
    public final float equipProgress;
    private static final EventListeners EVENT_LISTENERS = new EventListeners();

    public EventRenderFirstPersonItemBase(float equipProgress, float swingProgress) {
        this.equipProgress = equipProgress;
        this.swingProgress = swingProgress;
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }
}
