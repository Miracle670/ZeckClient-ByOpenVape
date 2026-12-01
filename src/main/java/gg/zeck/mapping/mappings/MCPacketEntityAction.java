package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.mappings.MPacketIdFactory;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.wrapper.impl.ForgeVersion;

public class MCPacketEntityAction
extends Mapping {
    private MappingMethod actionIdConstructor;
    private MappingMethod actionConstructor;

    public MCPacketEntityAction() {
        this(MPacketIdFactory.getPacketMappingControlFlowState());
    }

    private MCPacketEntityAction(GuiComponent[] controlFlowState) {
        super(MappedClasses.Dj);
        if (controlFlowState != null) {
            if (ForgeVersion.MC_1_7_10.Y()) {
                this.actionConstructor = this.Y("<init>", false, Void.TYPE, new Class[]{MappedClasses.zc, MappedClasses.Do});
            } else {
                this.actionIdConstructor = this.Y("<init>", false, Void.TYPE, new Class[]{MappedClasses.zc, Integer.TYPE});
            }
            return;
        }
        this.actionIdConstructor = this.Y("<init>", false, Void.TYPE, new Class[]{MappedClasses.zc, Integer.TYPE});
    }

    public Object createPacket(Object entity, int actionId) {
        return this.actionIdConstructor.newInstance(entity, actionId);
    }

    public Object createPacket(Object entity, Object action) {
        return this.actionConstructor.newInstance(entity, action);
    }
}
