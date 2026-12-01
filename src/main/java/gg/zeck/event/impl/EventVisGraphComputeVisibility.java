package gg.zeck.event.impl;

import gg.zeck.Zeck;
import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;
import gg.zeck.module.world.XRay;
import gg.zeck.wrapper.impl.SetVisibility;

public class EventVisGraphComputeVisibility
extends Event {
    private static final EventListeners EVENT_LISTENERS = new EventListeners();

    public static EventListeners getEventListeners() {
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


    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    public EventVisGraphComputeVisibility() {
    }

    public EventVisGraphComputeVisibility(Object ignoredVisGraphHandle) {
    }

    public static Object getVisibility() {
        SetVisibility setVisibility = new SetVisibility(Zeck.INSTANCE.getMappingsMapperCompat().setVisibility.constructor.newInstance(new Object[0]));
        setVisibility.setAllVisible(true);
        return setVisibility.getObject();
    }
}

