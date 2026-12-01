package gg.zeck.event.impl;

import gg.zeck.config.Profile;
import gg.zeck.event.EventListeners;
import gg.zeck.event.IEvent;
import org.jetbrains.annotations.Nullable;

public class ProfileChangeEvent
implements IEvent {
    private static final EventListeners EVENT_LISTENERS = new EventListeners();
    private final Profile newProfile;
    @Nullable
    private final Profile previousProfile;

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    public ProfileChangeEvent(@Nullable Profile previousProfile, Profile newProfile) {
        this.previousProfile = previousProfile;
        this.newProfile = newProfile;
    }

    public Profile getNewProfile() {
        return this.newProfile;
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    public Profile getPreviousProfile() {
        return this.previousProfile;
    }
}
