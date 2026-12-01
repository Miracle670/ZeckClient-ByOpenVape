package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ITooltipFlag
extends Wrapper {
    public static ITooltipFlag water() {
        return new ITooltipFlag(ITooltipFlag.zeckInstance.getMappingsMapperCompat().clipContextFluidMode.getWater());
    }

    public ITooltipFlag(Object handle) {
        super(handle);
    }
}
