package gg.zeck.event.impl;

import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;
import gg.zeck.wrapper.impl.ItemRenderer;

public class EventRenderItemInFirstPerson
extends Event {
    private final Object itemRendererHandle;
    public final float partialTicks;
    private static final EventListeners EVENT_LISTENERS = new EventListeners();

    public EventRenderItemInFirstPerson(Object itemRendererHandle, float partialTicks) {
        this.itemRendererHandle = itemRendererHandle;
        this.partialTicks = partialTicks;
    }

    public ItemRenderer getItemRenderer() {
        return new ItemRenderer(this.itemRendererHandle);
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }
}
