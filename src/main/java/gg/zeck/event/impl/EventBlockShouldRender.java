package gg.zeck.event.impl;

import gg.zeck.Zeck;
import gg.zeck.event.Event;
import gg.zeck.event.EventListeners;
import gg.zeck.module.world.XRay;
import gg.zeck.wrapper.impl.Block;

public class EventBlockShouldRender
extends Event {
    private final Block block;
    private static final EventListeners EVENT_LISTENERS = new EventListeners();

    public EventBlockShouldRender(Object blockHandle) {
        this.block = new Block(blockHandle);
    }

    @Override
    public boolean fire() {
        XRay xRay = Zeck.INSTANCE.getModManager().getXRayModule();
        if (xRay == null || !xRay.boolean_r()) {
            return false;
        }
        xRay.onBlockSideRender(this);
        return this.isCanceled();
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    public Block getBlock() {
        return this.block;
    }


    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }
}

