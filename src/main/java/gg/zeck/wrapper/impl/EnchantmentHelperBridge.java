package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class EnchantmentHelperBridge
extends Wrapper {
    public EnchantmentHelperBridge(Object handle) {
        super(handle);
    }

    public static EnchantmentRegistryAccess createLookup() {
        return new EnchantmentRegistryAccess(EnchantmentHelperBridge.zeckInstance.getMappingsMapperCompat().vanillaRegistries.createLookup());
    }
}
