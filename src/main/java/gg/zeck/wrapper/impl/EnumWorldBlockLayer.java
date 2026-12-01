package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MEnumWorldBlockLayer;
import gg.zeck.wrapper.Wrapper;

public class EnumWorldBlockLayer
extends Wrapper {
    private static EnumWorldBlockLayer translucent;
    private static EnumWorldBlockLayer solid;

    public static EnumWorldBlockLayer translucent() {
        if (translucent == null) {
            translucent = new EnumWorldBlockLayer(MEnumWorldBlockLayer.getTranslucent(EnumWorldBlockLayer.zeckInstance.getMappingsMapperCompat().worldBlockLayer));
        }
        return translucent;
    }


    public EnumWorldBlockLayer(Object handle) {
        super(handle);
    }

    public static EnumWorldBlockLayer solid() {
        if (solid == null) {
            solid = new EnumWorldBlockLayer(MEnumWorldBlockLayer.getSolid(EnumWorldBlockLayer.zeckInstance.getMappingsMapperCompat().worldBlockLayer));
        }
        return solid;
    }
}

