package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class EnumHand
extends Wrapper {
    public static EnumHand mainHand() {
        return new EnumHand(EnumHand.zeckInstance.getMappingsMapperCompat().DX.getMainHand());
    }

    public static EnumHand offHand() {
        return new EnumHand(EnumHand.zeckInstance.getMappingsMapperCompat().DX.getOffHand());
    }

    public EnumHand(Object wrappedObject) {
        super(wrappedObject);
    }
}
