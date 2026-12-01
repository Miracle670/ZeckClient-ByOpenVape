package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MResourceKey;
import gg.zeck.wrapper.Wrapper;

public class ResourceKey
extends Wrapper {
    public ResourceKey(Object wrappedObject) {
        super(wrappedObject);
    }

    public ResourceLocation getLocation() {
        return new ResourceLocation(MResourceKey.getLocation(ResourceKey.zeckInstance.getMappingsMapperCompat().P, this.I));
    }
}
