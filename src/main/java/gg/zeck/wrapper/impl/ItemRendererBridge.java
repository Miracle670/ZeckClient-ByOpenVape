package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ItemRendererBridge
extends Wrapper {
    public static ItemRendererBridge firstPerson() {
        return new ItemRendererBridge(ItemRendererBridge.zeckInstance.getMappingsMapperCompat().legacyItemCameraTransformType.getFirstPerson());
    }

    public ItemRendererBridge(Object handle) {
        super(handle);
    }
}
