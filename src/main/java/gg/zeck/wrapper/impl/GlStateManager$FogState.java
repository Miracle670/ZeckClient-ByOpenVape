package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class GlStateManager$FogState
extends Wrapper {
    public GlStateManager$FogState(Object fogStateHandle) {
        super(fogStateHandle);
    }

    public void reset() {
        GlStateManager$FogState.zeckInstance.getMappingsMapperCompat().glFogStateObject.reset(this.I);
    }

    public GlStateManagerFogStateBridge getFogMode() {
        Object fogModeHandle = GlStateManager$FogState.zeckInstance.getMappingsMapperCompat().glFogStateObject
                .getCurrent(this.I);
        return new GlStateManagerFogStateBridge(fogModeHandle);
    }
}
