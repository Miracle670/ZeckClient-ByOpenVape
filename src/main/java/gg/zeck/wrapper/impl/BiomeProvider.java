package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MBiomeProviderBridge;
import gg.zeck.wrapper.Wrapper;

public class BiomeProvider
extends Wrapper {
    public Iterable getAllEffects() {
        return MBiomeProviderBridge.getAllEffects(BiomeProvider.zeckInstance.getMappingsMapperCompat().K, this.I);
    }

    public BiomeProvider(Object wrappedObject) {
        super(wrappedObject);
    }
}
