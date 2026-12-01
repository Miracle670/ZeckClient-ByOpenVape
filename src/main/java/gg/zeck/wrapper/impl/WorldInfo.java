package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class WorldInfo
extends Wrapper {
    public long getWorldTime() {
        return WorldInfo.zeckInstance.getMappingsMapperCompat().worldInfo.getWorldTime(this.I);
    }

    public WorldInfo(Object wrappedObject) {
        super(wrappedObject);
    }
}
