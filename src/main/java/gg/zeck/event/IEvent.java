package gg.zeck.event;

import gg.zeck.event.EventBus;
import gg.zeck.event.EventListeners;

public interface IEvent {
    public EventListeners getListeners();

    default public boolean fire() {
        EventBus.getInstance().post(this);
        return true;
    }
}

