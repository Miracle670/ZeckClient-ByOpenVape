package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MInventoryListBridge;
import gg.zeck.wrapper.Wrapper;
import java.util.List;

public class InventoryListBridge
extends Wrapper {
    public List getSlots() {
        return MInventoryListBridge.getSlots(InventoryListBridge.zeckInstance.getMappingsMapperCompat().equipmentSlotGroup, this.I);
    }

    public InventoryListBridge(Object handle) {
        super(handle);
    }

    public static InventoryListBridge armor() {
        return new InventoryListBridge(MInventoryListBridge.getArmor(InventoryListBridge.zeckInstance.getMappingsMapperCompat().equipmentSlotGroup));
    }
}
