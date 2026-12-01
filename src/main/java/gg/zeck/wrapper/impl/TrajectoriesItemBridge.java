package gg.zeck.wrapper.impl;

public class TrajectoriesItemBridge
extends Item {
    public static boolean isCharged(ItemStack itemStack) {
        return TrajectoriesItemBridge.zeckInstance.getMappingsMapperCompat().RX.isCharged(itemStack.getObject());
    }

    public TrajectoriesItemBridge(Object handle) {
        super(handle);
    }
}
