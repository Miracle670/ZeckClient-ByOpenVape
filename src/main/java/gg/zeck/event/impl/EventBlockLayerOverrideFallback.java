package gg.zeck.event.impl;

import gg.zeck.Zeck;
import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;

public class EventBlockLayerOverrideFallback
extends Event {
    private static final EventListeners EVENT_LISTENERS = new EventListeners();

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }


    @Override
    public boolean fire() {
        if (!Zeck.INSTANCE.isEnabled()) {
            this.setCancelled(true);
        }
        return super.fire();
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }
}

