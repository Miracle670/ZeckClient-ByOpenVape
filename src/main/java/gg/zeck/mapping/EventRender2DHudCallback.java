package gg.zeck.mapping;

import gg.zeck.event.impl.EventRender2D;
import gg.zeck.mapping.InsertedCallbackMarker;

/** 26.x: called before GuiRenderer.render() to draw the HUD modules. */
public class EventRender2DHudCallback
extends InsertedCallbackMarker {
    public static void call() {
        EventRender2D.createHud();
    }
}