package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class NonNullList
extends Wrapper {
    public NonNullList(Object listHandle) {
        super(listHandle);
    }

    public static NonNullList create() {
        return new NonNullList(NonNullList.zeckInstance.getMappingsMapperCompat().nonNullList.create());
    }
}
