package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.wrapper.impl.ResourceLocationConstantPair;

public class MResourceLocationConstantsBridge
extends Mapping {
    private final MappingField guiField;
    private final MappingField itemsField;

    public Object getItems() {
        return this.itemsField.getObject(null);
    }

    public Object getGui() {
        return this.guiField.getObject(null);
    }


    public MResourceLocationConstantsBridge() {
        this(ResourceLocationConstantPair.getControlFlowState());
    }

    private MResourceLocationConstantsBridge(GuiComponent[] controlFlowState) {
        super(MappedClasses.qq);
        this.guiField = this.registerStaticField("GUI", true, MappedClasses.zC);
        this.itemsField = this.registerStaticField("ITEMS", true, MappedClasses.zC);
        if (controlFlowState != null) {
            GuiComponent.setLegacyComponentState(new GuiComponent[5]);
        }
    }
}

