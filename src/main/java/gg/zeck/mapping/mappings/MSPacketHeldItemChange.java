package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingMethod;

public class MSPacketHeldItemChange
extends Mapping {
    private final MappingMethod closeWindowPacketConstructor;

    public MSPacketHeldItemChange() {
        super(MappedClasses.l7);
        this.closeWindowPacketConstructor = this.Y("<init>", false, Void.TYPE, new Class[]{Integer.TYPE});
    }

    public Object createCloseWindowPacket(int windowId) {
        return this.closeWindowPacketConstructor.newInstance(windowId);
    }
}

