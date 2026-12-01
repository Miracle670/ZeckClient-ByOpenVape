package gg.zeck.event.impl;

import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.wrapper.impl.Entity;
import org.jetbrains.annotations.Nullable;

public class EventEntityUpdateBase
extends Event {
    @Nullable
    private Entity entity;
    private static final EventListeners EVENT_LISTENERS = new EventListeners();
    private final Object entityHandle;

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    @Override
    public boolean fire() {
        if (!MappedClasses.z5.isInstance(this.entityHandle)) {
            return false;
        }
        return super.fire();
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    EventEntityUpdateBase(Object entityHandle) {
        this.entityHandle = entityHandle;
    }

    public Entity getEntity() {
        if (this.entity == null) {
            this.entity = new Entity(this.entityHandle);
        }
        return this.entity;
    }

}

