package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.mappings.MIAttributeInstance;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.wrapper.impl.ForgeVersion;
import java.util.UUID;

public class MAttributeModifier
extends Mapping {
    private MappingField idField;
    private MappingMethod getIdMethod;
    private final MappingMethod getAmountMethod;
    private final MappingField amountField;

    public static UUID getUuid(MAttributeModifier mapping, Object attributeModifier) {
        return mapping.readUuid(attributeModifier);
    }


    private Object readResourceLocation(Object attributeModifier) {
        return this.idField.getObject(attributeModifier);
    }

    private UUID readUuid(Object attributeModifier) {
        return (UUID)this.getIdMethod.invokeObject(attributeModifier, new Object[0]);
    }

    public double getAmount(Object attributeModifier) {
        if (this.amountField != null) {
            return this.amountField.getDouble(attributeModifier);
        }
        return this.getAmountMethod.invokeDouble(attributeModifier, new Object[0]);
    }

    public static Object getResourceLocation(MAttributeModifier mapping, Object attributeModifier) {
        return mapping.readResourceLocation(attributeModifier);
    }

    public MAttributeModifier() {
        this(MIAttributeInstance.B());
    }

    private MAttributeModifier(String mappingState) {
        super(MappedClasses.z_);
        if (mappingState != null && ForgeVersion.MC_1_21_0.d()) {
            this.idField = this.J("id", true, MappedClasses.zC);
        } else {
            this.getIdMethod = this.Y("getID", true, UUID.class, new Class[]{});
        }
        if (ForgeVersion.MC_1_21_0.d()) {
            this.amountField = this.J("amount", true, Double.TYPE);
            this.getAmountMethod = null;
        } else {
            this.amountField = null;
            this.getAmountMethod = this.Y("getAmount", true, Double.TYPE, new Class[]{});
        }
        if (GuiComponent.getLegacyComponentState() == null) {
            MIAttributeInstance.k("QRcZV");
        }
    }
}

