package gg.zeck.mapping;

import gg.zeck.event.impl.EventPreTick;
import gg.zeck.mapping.InsertedTickCallbackBase;

public class EventPreTickCallback
extends InsertedTickCallbackBase {
    public static void call() {
        new EventPreTick().fire();
    }
}
