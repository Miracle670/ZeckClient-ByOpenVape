package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MIAttributeInstance;
import gg.zeck.wrapper.Wrapper;

import java.util.Collection;
import java.util.UUID;

public class AttributeInstance
extends Wrapper {
    public AttributeInstance(Object object) {
        super(object);
    }

    public AttributeModifier getModifier(UUID uUID) {
        return new AttributeModifier(MIAttributeInstance.x(AttributeInstance.zeckInstance.getMappings().Rv, this.I, uUID));
    }

    public void applyModifier(AttributeModifier attributeModifier) {
        MIAttributeInstance.b(AttributeInstance.zeckInstance.getMappings().Rv, this.I, attributeModifier.getObject());
    }


    public Collection I() {
        if (ForgeVersion.MC_1_16_5.d()) {
            return MIAttributeInstance.d(AttributeInstance.zeckInstance.getMappings().Rv, this.I);
        }
        return MIAttributeInstance.h(AttributeInstance.zeckInstance.getMappings().Rv, this.I);
    }

    public double W() {
        return MIAttributeInstance.I(AttributeInstance.zeckInstance.getMappings().Rv, this.I);
    }

    public void I(double d) {
        MIAttributeInstance.W(AttributeInstance.zeckInstance.getMappings().Rv, this.I, d);
    }

    public void J() {
        MIAttributeInstance.V(AttributeInstance.zeckInstance.getMappings().Rv, this.I);
    }
}

