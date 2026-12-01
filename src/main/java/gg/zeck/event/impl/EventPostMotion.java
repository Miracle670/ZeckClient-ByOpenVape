package gg.zeck.event.impl;

import gg.zeck.event.impl.EventMotion;
import gg.zeck.wrapper.impl.Entity;

public class EventPostMotion
extends EventMotion {
    @Override
    public boolean fire() {
        if (player.isNull()) {
            return false;
        }
        boolean fired = super.fire();
        player.T(EventMotion.getSavedRidingEntity());
        return fired;
    }


    public EventPostMotion(Object playerHandle) {
        super(new Entity(playerHandle));
    }
}

