package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;
import java.util.Collection;

public class ItemAttributeModifiers
extends Wrapper {
    public int size() {
        return ItemAttributeModifiers.zeckInstance.getMappingsMapperCompat().itemAttributeModifiers.size(this.I);
    }

    public boolean put(Object key, Object value) {
        return ItemAttributeModifiers.zeckInstance.getMappingsMapperCompat().itemAttributeModifiers.put(this.I, key, value);
    }

    public Collection values() {
        return ItemAttributeModifiers.zeckInstance.getMappingsMapperCompat().itemAttributeModifiers.values(this.I);
    }

    public ItemAttributeModifiers(Object handle) {
        super(handle);
    }
}
