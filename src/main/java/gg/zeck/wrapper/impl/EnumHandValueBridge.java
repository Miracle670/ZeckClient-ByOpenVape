package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MEnumHandBridge;
import gg.zeck.wrapper.Wrapper;

public class EnumHandValueBridge
extends Wrapper {
    public static EnumHandValueBridge v() {
        return new EnumHandValueBridge(MEnumHandBridge.c(EnumHandValueBridge.zeckInstance.getMappingsMapperCompat().hR));
    }

    public EnumHandValueBridge(Object object) {
        super(object);
    }
}

