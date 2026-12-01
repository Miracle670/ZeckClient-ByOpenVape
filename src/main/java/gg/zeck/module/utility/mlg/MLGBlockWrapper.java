package gg.zeck.module.utility.mlg;

import gg.zeck.mapping.mappings.MMLGBlockWrapper;
import gg.zeck.wrapper.Wrapper;

public class MLGBlockWrapper
extends Wrapper {
    public MLGBlockWrapper(Object handle) {
        super(handle);
    }

    public static Object getWaterBlock() {
        return MMLGBlockWrapper.getWater(MLGBlockWrapper.zeckInstance.getMappingsMapperCompat().Rj);
    }

    public static Object getLavaBlock() {
        return MMLGBlockWrapper.getLava(MLGBlockWrapper.zeckInstance.getMappingsMapperCompat().Rj);
    }
}
