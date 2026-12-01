package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MEntityFishHook;
import gg.zeck.wrapper.Wrapper;

public class EntityFishHookState
extends Wrapper {
    public boolean isOpen() {
        return MEntityFishHook.isOpen(EntityFishHookState.zeckInstance.getMappingsMapperCompat().nettyChannel, this.I);
    }

    public CaughtEntity eventLoop() {
        return new CaughtEntity(MEntityFishHook.eventLoop(EntityFishHookState.zeckInstance.getMappingsMapperCompat().nettyChannel, this.I));
    }

    public EntityFishHookState(Object object) {
        super(object);
    }
}
