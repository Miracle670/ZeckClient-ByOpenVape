package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.wrapper.Wrapper;
import gg.zeck.wrapper.impl.ForgeVersion;

public class MGuiContainerCreativeSlot
extends Mapping {
    private final MappingField wrappedSlotField;

    public MGuiContainerCreativeSlot() {
        this(MSlot.getSlotControlFlowState());
    }

    private MGuiContainerCreativeSlot(int[] slotMappingState) {
        super(MappedClasses.VG);
        if (slotMappingState != null) {
            this.wrappedSlotField = this.J("slot", true, MappedClasses.YQ);
            return;
        }
        if (ForgeVersion.MC_1_7_10.L()) {
            this.wrappedSlotField = this.J("field_148332_b", Wrapper.isNativeAvailable, MappedClasses.YQ);
        } else {
            this.wrappedSlotField = this.J("slot", true, MappedClasses.YQ);
        }
    }

    public Object getWrappedSlot(Object creativeSlotHandle) {
        return this.wrappedSlotField.getObject(creativeSlotHandle);
    }

}
