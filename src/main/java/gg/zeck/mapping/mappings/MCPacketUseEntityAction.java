package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingMethod;

public class MCPacketUseEntityAction
extends Mapping {
    private final MappingMethod getTypeMethod;

    public MCPacketUseEntityAction() {
        super(MappedClasses.lw);
        this.getTypeMethod = this.methodBuilder("getType", MappedClasses.D5, new Class[]{}).setSkipAccessorGeneration(true).buildMethod();
    }

    public Object getType(Object action) {
        return this.getTypeMethod.invokeObject(action, new Object[0]);
    }
}

