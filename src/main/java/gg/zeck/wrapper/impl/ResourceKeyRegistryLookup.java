package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

import java.util.Optional;

public class ResourceKeyRegistryLookup
extends Wrapper {
    public ResourceKeyRegistryLookup(Object lookupHandle) {
        super(lookupHandle);
    }

    public EnchantmentHolder getOrThrow(ResourceKey resourceKey) {
        Object holderHandle = ResourceKeyRegistryLookup.zeckInstance.getMappingsMapperCompat()
                .resourceKeyRegistryLookup.getOrThrow(this.getObject(), resourceKey.getObject());
        return new EnchantmentHolder(holderHandle);
    }

    public Optional<Object> get(ResourceKey resourceKey) {
        return ResourceKeyRegistryLookup.zeckInstance.getMappingsMapperCompat()
                .resourceKeyRegistryLookup.get(this.getObject(), resourceKey.getObject());
    }
}
