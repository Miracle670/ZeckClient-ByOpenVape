package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MEmptyItemAttributeModifiers;

public class EmptyItemAttributeModifiers
extends ItemAttributeModifiers {
    public static EmptyItemAttributeModifiers create() {
        return new EmptyItemAttributeModifiers(MEmptyItemAttributeModifiers.create(EmptyItemAttributeModifiers.zeckInstance.getMappingsMapperCompat().Rw));
    }

    public EmptyItemAttributeModifiers(Object wrappedObject) {
        super(wrappedObject);
    }
}
