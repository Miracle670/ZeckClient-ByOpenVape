package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class SetVisibility
extends Wrapper {
    public SetVisibility(Object wrappedObject) {
        super(wrappedObject);
    }

    public void setAllVisible(boolean visible) {
        SetVisibility.zeckInstance.getMappingsMapperCompat().setVisibility.setAllVisible(this.I, visible);
    }
}
