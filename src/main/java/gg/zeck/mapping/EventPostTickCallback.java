package gg.zeck.mapping;

import gg.zeck.event.impl.EventPostTick;
import gg.zeck.mapping.InsertedTickCallbackBase;

public class EventPostTickCallback
extends InsertedTickCallbackBase {
    public static void call() {
        new EventPostTick().fire();
    }
}

