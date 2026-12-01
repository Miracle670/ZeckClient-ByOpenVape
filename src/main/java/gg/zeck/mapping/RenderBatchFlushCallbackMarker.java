package gg.zeck.mapping;

import gg.zeck.mapping.InsertedCallbackMarker;
import gg.zeck.utils.render.RenderBatchManager;

public class RenderBatchFlushCallbackMarker
extends InsertedCallbackMarker {
    public static void call() {
        RenderBatchManager.getInstance().refreshTargetFramebuffer();
    }
}

