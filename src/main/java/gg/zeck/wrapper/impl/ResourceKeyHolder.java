package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ResourceKeyHolder
extends Wrapper {
    public static ResourceKey gold() {
        return new ResourceKey(ResourceKeyHolder.zeckInstance.getMappingsMapperCompat().qV.getGold());
    }

    public ResourceKeyHolder(Object wrappedObject) {
        super(wrappedObject);
    }
}
