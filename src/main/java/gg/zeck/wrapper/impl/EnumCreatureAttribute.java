package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class EnumCreatureAttribute
extends Wrapper {

    public static EnumCreatureAttribute undefined() {
        if (ForgeVersion.MC_1_21_0.d()) {
            return null;
        }
        Object attributeHandle = EnumCreatureAttribute.zeckInstance.getMappingsMapperCompat()
                .enumCreatureAttributeBridge.getUndefined();
        return new EnumCreatureAttribute(attributeHandle);
    }

    public EnumCreatureAttribute(Object attributeHandle) {
        super(attributeHandle);
    }
}

