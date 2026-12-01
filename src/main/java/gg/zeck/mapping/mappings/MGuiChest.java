package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.mapping.mappings.MGuiContainer;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.wrapper.impl.ForgeVersion;

public class MGuiChest
extends Mapping {
    private final MappingField lowerChestInventoryField;

    public Object getLowerChestInventory(Object screenHandle) {
        return this.lowerChestInventoryField.getObject(screenHandle);
    }

    public MGuiChest() {
        this(MGuiContainer.l());
    }

    private MGuiChest(String[] legacyMappingState) {
        super(MappedClasses.qs);
        if (legacyMappingState != null) {
            if (ForgeVersion.MC_1_16_5.d()) {
                this.lowerChestInventoryField = this.registerInstanceFieldForOwner(
                        MappedClasses.zZ, "lowerChestInventory", true, MappedClasses.l0);
            } else {
                this.lowerChestInventoryField = this.J("lowerChestInventory", true, MappedClasses.l0);
            }
            if (GuiComponent.getLegacyComponentState() == null) {
                MGuiContainer.r(new String[4]);
            }
            return;
        }
        this.lowerChestInventoryField = this.J("lowerChestInventory", true, MappedClasses.l0);
        if (GuiComponent.getLegacyComponentState() == null) {
            MGuiContainer.r(new String[4]);
        }
    }

}
