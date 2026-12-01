package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class PlayerDiggingAction
extends Wrapper {
    public static PlayerDiggingAction releaseUseItem() {
        return new PlayerDiggingAction(PlayerDiggingAction.zeckInstance.getMappingsMapperCompat().Ci.getReleaseUseItem());
    }

    public PlayerDiggingAction(Object wrappedObject) {
        super(wrappedObject);
    }
}
