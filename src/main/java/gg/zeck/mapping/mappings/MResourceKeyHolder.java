package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.mapping.mappings.MEquippable;
import gg.zeck.ui.click.component.GuiComponent;

public class MResourceKeyHolder
extends Mapping {
    private static final String GOLD_FIELD_NAME = "GOLD";
    private final MappingField goldField;


    public MResourceKeyHolder() {
        this(MEquippable.p());
    }

    private MResourceKeyHolder(String controlFlowMarker) {
        super(MappedClasses.qL);
        this.goldField = this.registerStaticField(GOLD_FIELD_NAME, true, MappedClasses.qB);
        if (GuiComponent.getLegacyComponentState() == null) {
            MEquippable.z("Xwix5b");
        }
    }

    public Object getGold() {
        return this.goldField.getObject(null);
    }
}

