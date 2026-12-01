package gg.zeck.event.impl;

import gg.zeck.Zeck;
import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;
import gg.zeck.module.world.XRay;

public class EventVisGraphSetOpaqueCube
extends Event {
    private static final EventListeners EVENT_LISTENERS = new EventListeners();

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    @Override
    public boolean fire() {
        XRay xRay = Zeck.INSTANCE.getModManager().getXRayModule();
        if (xRay == null || !xRay.boolean_r()) {
            return false;
        }
        this.setCancelled(true);
        return true;
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

}

