package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class OpenedChestTypeSentinel
extends Wrapper {
    public OpenedChestTypeSentinel(Object wrappedObject) {
        super(wrappedObject);
    }

    public static OpenedChestTypeSentinel basic() {
        return new OpenedChestTypeSentinel(OpenedChestTypeSentinel.zeckInstance.getMappingsMapperCompat().CD.getBasic());
    }
}
