package gg.zeck.mapping;

import gg.zeck.event.impl.EventRender2D;
import gg.zeck.mapping.InsertedCallbackMarker;

public class EventRender2DStaticCallback
extends InsertedCallbackMarker {
    public static void call() {
        EventRender2D.create();
    }
}

