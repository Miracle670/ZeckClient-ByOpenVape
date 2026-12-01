package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ItemAttributeModifiersComponent$Entry
extends Wrapper {
    public EquipmentSlotGroup getEquipmentSlotGroup() {
        Holder attributeHolder = new Holder(ItemAttributeModifiersComponent$Entry.zeckInstance.getMappingsMapperCompat().DN.getAttribute(this.I));
        return new EquipmentSlotGroup(attributeHolder.N());
    }

    public AttributeModifier getModifier() {
        return new AttributeModifier(ItemAttributeModifiersComponent$Entry.zeckInstance.getMappingsMapperCompat().DN.getModifier(this.I));
    }

    public ItemAttributeModifiersComponent$Entry(Object wrappedObject) {
        super(wrappedObject);
    }
}
