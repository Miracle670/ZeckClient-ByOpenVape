package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ResourceLocation
extends Wrapper {
    public static ResourceLocation create(String location) {
        return new ResourceLocation(ResourceLocation.zeckInstance.getMappingsMapperCompat().resourceLocation.create(location));
    }

    public String getResourcePath() {
        return ResourceLocation.zeckInstance.getMappingsMapperCompat().resourceLocation.getPath(this.I);
    }

    public ResourceLocation(Object resourceLocationHandle) {
        super(resourceLocationHandle);
    }
}
