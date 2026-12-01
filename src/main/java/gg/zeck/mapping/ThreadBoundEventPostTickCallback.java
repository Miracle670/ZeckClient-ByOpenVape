package gg.zeck.mapping;

import gg.zeck.event.impl.EventThreadBoundPostTick;
import gg.zeck.event.impl.EventTickBase;
import gg.zeck.mapping.ThreadBoundTickCallbackBase;

public class ThreadBoundEventPostTickCallback
extends ThreadBoundTickCallbackBase {
    public static void call() {
        if (Thread.currentThread().equals(EventTickBase.PRE_TICK_EXECUTOR.getOwnerThread())) {
            new EventThreadBoundPostTick().fire();
        }
    }

}

