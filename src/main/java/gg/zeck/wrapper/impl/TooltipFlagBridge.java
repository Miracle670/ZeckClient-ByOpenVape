package gg.zeck.wrapper.impl;

import gg.zeck.Zeck;
import gg.zeck.wrapper.Wrapper;

public class TooltipFlagBridge
extends Wrapper {

    public TooltipFlagBridge(Object handle) {
        super(handle);
    }

    public static TooltipFlagBridge searchTab() {
        if (ForgeVersion.MC_1_20_6.d()) {
            Zeck.notifyNativeStackTrace();
        }
        return new TooltipFlagBridge(TooltipFlagBridge.zeckInstance.getMappings().creativeTabsSearch.getSearchTab());
    }
}

