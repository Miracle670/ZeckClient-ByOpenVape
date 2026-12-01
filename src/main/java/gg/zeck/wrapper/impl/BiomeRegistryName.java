package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MBiomeRegistryName;
import gg.zeck.wrapper.Wrapper;

public class BiomeRegistryName
extends Wrapper {
    public String n() {
        return MBiomeRegistryName.getName(BiomeRegistryName.zeckInstance.getMappingsMapperCompat().hq, this.I);
    }

    public BiomeRegistryName(Object object) {
        super(object);
    }
}
