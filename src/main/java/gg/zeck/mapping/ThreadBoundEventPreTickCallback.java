package gg.zeck.mapping;

import gg.zeck.event.impl.EventThreadBoundPreTick;
import gg.zeck.event.impl.EventTickBase;
import gg.zeck.mapping.ThreadBoundTickCallbackBase;

public class ThreadBoundEventPreTickCallback
extends ThreadBoundTickCallbackBase {
    public static void call() {
        if (Thread.currentThread().equals(EventTickBase.PRE_TICK_EXECUTOR.getOwnerThread())) {
            new EventThreadBoundPreTick().fire();
        }
    }

}

