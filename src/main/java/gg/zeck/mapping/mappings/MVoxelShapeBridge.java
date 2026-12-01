package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingMethod;

public class MVoxelShapeBridge
extends Mapping {
    private final MappingMethod bufferSourceMethod;

    public MVoxelShapeBridge() {
        super(MappedClasses.ZL);
        this.bufferSourceMethod = this.Y("bufferSource", true, MappedClasses.q6, new Class[]{});
    }

    public Object getBufferSource(Object renderer) {
        return this.bufferSourceMethod.invokeObject(renderer, new Object[0]);
    }
}

