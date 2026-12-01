package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MSoundEventRegistryName;
import gg.zeck.wrapper.Wrapper;

public class SoundEventRegistryName
extends Wrapper {
    public ResourceLocation getRegistryName() {
        return new ResourceLocation(MSoundEventRegistryName.getName(SoundEventRegistryName.zeckInstance.getMappingsMapperCompat().h9, this.I));
    }

    public SoundEventRegistryName(Object wrappedObject) {
        super(wrappedObject);
    }
}
