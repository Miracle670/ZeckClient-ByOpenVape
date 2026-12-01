package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MItems;
import gg.zeck.wrapper.Wrapper;

public class Items
extends Wrapper {
    public static Items perspective() {
        return new Items(MItems.getPerspective(Items.zeckInstance.getMappingsMapperCompat().projectionType));
    }

    public static Items orthographic() {
        return new Items(MItems.getOrthographic(Items.zeckInstance.getMappingsMapperCompat().projectionType));
    }

    public Items(Object handle) {
        super(handle);
    }
}
