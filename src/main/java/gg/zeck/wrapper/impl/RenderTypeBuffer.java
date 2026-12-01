package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MRenderTypeBufferBridge;
import gg.zeck.wrapper.Wrapper;

public class RenderTypeBuffer
extends Wrapper {
    public RenderTypeBuffer(Object handle) {
        super(handle);
    }

    public void onInputReceived() {
        MRenderTypeBufferBridge.onInputReceived(RenderTypeBuffer.zeckInstance.getMappingsMapperCompat().framerateLimitTracker, this.getObject());
    }
}
