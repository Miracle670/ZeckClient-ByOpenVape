package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class TextComponentTranslation
extends Wrapper {
    public Object getModelIdentity() {
        return TextComponentTranslation.zeckInstance.getMappings().trackingItemStackRenderState.getModelIdentity(this.I);
    }

    public TextComponentTranslation(Object handle) {
        super(handle);
    }
}
