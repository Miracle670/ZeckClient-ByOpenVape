package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ChestType
extends Wrapper {
    public ChestType(Object object) {
        super(object);
    }

    public static ChestType e() {
        return new ChestType(ChestType.zeckInstance.getMappingsMapperCompat().qa.getFallDamageResetting());
    }
}
