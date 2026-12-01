package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;
import java.util.List;

public class GlStateManagerFogStateBridge
extends Wrapper {
    public List<String> getItemStates() {
        return (List<String>)GlStateManagerFogStateBridge.zeckInstance.getMappingsMapperCompat().q2.getItemStates(this.I);
    }

    public GlStateManagerFogStateBridge(Object wrappedObject) {
        super(wrappedObject);
    }
}
