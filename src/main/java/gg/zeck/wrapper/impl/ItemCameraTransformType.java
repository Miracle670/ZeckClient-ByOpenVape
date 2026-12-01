package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ItemCameraTransformType
extends Wrapper {
    public ItemCameraTransformBase getItems() {
        return new ItemCameraTransformBase(ItemCameraTransformType.zeckInstance.getMappingsMapperCompat().repairable.getItems(this.I));
    }

    public ItemCameraTransformType(Object handle) {
        super(handle);
    }
}
