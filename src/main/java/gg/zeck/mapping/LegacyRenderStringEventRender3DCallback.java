package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.mapping.EventRender3DCallback;
import gg.zeck.mapping.InsertedCallbackMarker;
import gg.zeck.render.OffscreenRenderContext;
import gg.zeck.wrapper.impl.Minecraft;

public class LegacyRenderStringEventRender3DCallback
extends InsertedCallbackMarker {
    private static final String b = "hand";

    private static Exception a(Exception exception) {
        return exception;
    }

    public static void call(String string) {
        if (string.equals(b) && !OffscreenRenderContext.isRenderingOffscreen()) {
            float f = Minecraft.getTimer().renderPartialTicks();
            EventRender3DCallback eventRender3DCallback = new EventRender3DCallback(f);
            try {
                eventRender3DCallback.fire();
            }
            catch (Exception exception) {
                Zeck.logThrowable(exception);
            }
        }
    }
}
