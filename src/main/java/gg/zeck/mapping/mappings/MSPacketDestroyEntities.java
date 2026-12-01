package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.mapping.mappings.MMappedClassSlotNRegistration;

public class MSPacketDestroyEntities
extends Mapping {
    private final MappingField entityIdsField;

    public int[] getEntityIds(Object packet) {
        return this.entityIdsField.getIntArray(packet);
    }

    public MSPacketDestroyEntities() {
        this(MMappedClassSlotNRegistration.r());
    }

    private MSPacketDestroyEntities(int controlFlowState) {
        super(MappedClasses.qc);
        this.entityIdsField = this.J("a", false, int[].class);
    }

}

