package gg.zeck.event.impl;

import gg.zeck.config.PublicProfile;
import gg.zeck.event.EventListeners;
import gg.zeck.event.IEvent;

public class PublicProfileCreatedEvent
implements IEvent {
    private final PublicProfile profile;
    private static final EventListeners EVENT_LISTENERS = new EventListeners();

    public PublicProfile getProfile() {
        return this.profile;
    }

    public PublicProfileCreatedEvent(PublicProfile profile) {
        this.profile = profile;
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }
}
