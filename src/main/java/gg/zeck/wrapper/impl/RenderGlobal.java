package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class RenderGlobal
extends Wrapper {
    public RenderGlobal(Object renderGlobalHandle) {
        super(renderGlobalHandle);
    }

    public void loadRenderers() {
        RenderGlobal.zeckInstance.getMappingsMapperCompat().renderGlobal.loadRenderers(this.I);
    }
}
