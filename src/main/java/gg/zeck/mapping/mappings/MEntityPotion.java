package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.MappingMethodBuilder;
import gg.zeck.mapping.mappings.MSPacketMapChunkBulk;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.wrapper.impl.ForgeVersion;

public class MEntityPotion
extends Mapping {
    private MappingMethod getItemMethod;
    private MappingField potionDamageField;
    private MappingMethod getPotionMethod;

    public Object getPotionItem(Object potionEntityHandle) {
        if (ForgeVersion.MC_1_16_5.d()) {
            return this.getItemMethod.invokeObject(potionEntityHandle);
        }
        if (ForgeVersion.MC_1_12_2.d()) {
            return this.getPotionMethod.invokeObject(potionEntityHandle);
        }
        return this.potionDamageField.getObject(potionEntityHandle);
    }

    public MEntityPotion() {
        this(MSPacketMapChunkBulk.getMappingControlFlowToken());
    }

    private MEntityPotion(String mappingControlFlowToken) {
        super(MappedClasses.Zf);
        if (mappingControlFlowToken != null) {
            if (ForgeVersion.MC_1_16_5.d()) {
                this.getItemMethod = ((MappingMethodBuilder)((MappingMethodBuilder)this
                        .methodBuilder("getItem", MappedClasses.VK)
                        .setOwnerClass(MappedClasses.ub))
                        .setOwnerClassForVersion(ForgeVersion.MC_1_21_4.n(), MappedClasses.Y4))
                        .buildMethod();
            } else if (ForgeVersion.MC_1_12_2.d()) {
                this.getPotionMethod = this.Y("getPotion", true, MappedClasses.VK);
            } else {
                this.potionDamageField = this.J("potionDamage", true, MappedClasses.VK);
            }
            if (GuiComponent.getLegacyComponentState() == null) {
                MSPacketMapChunkBulk.setMappingControlFlowToken("JSVoh");
            }
            return;
        }
        if (ForgeVersion.MC_1_16_5.d()) {
            this.getPotionMethod = this.Y("getPotion", true, MappedClasses.VK);
        }
        this.potionDamageField = this.J("potionDamage", true, MappedClasses.VK);
        if (GuiComponent.getLegacyComponentState() == null) {
            MSPacketMapChunkBulk.setMappingControlFlowToken("JSVoh");
        }
    }
}
