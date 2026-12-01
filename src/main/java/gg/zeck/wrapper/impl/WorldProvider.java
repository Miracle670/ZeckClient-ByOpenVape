package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class WorldProvider
extends Wrapper {
    public boolean hasNoSky() {
        return WorldProvider.zeckInstance.getMappingsMapperCompat().worldProvider.hasNoSky(this.I);
    }

    public WorldProvider(Object wrappedObject) {
        super(wrappedObject);
    }
}
