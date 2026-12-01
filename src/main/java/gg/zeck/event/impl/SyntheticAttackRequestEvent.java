package gg.zeck.event.impl;

import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;
import gg.zeck.module.Mod;

public class SyntheticAttackRequestEvent
extends Event {
    private static final EventListeners EVENT_LISTENERS = new EventListeners();
    private final Mod source;

    public Mod getSource() {
        return this.source;
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    public SyntheticAttackRequestEvent(Mod mod) {
        this.source = mod;
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }
}
