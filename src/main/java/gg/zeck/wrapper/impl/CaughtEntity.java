package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MCaughtEntityActionBridge;
import gg.zeck.wrapper.Wrapper;

public class CaughtEntity
extends Wrapper {
    public CaughtEntity(Object object) {
        super(object);
    }

    public boolean inEventLoop() {
        return MCaughtEntityActionBridge.inEventLoop(CaughtEntity.zeckInstance.getMappingsMapperCompat().eventLoop, this.I);
    }

    public void execute(Runnable runnable) {
        MCaughtEntityActionBridge.execute(CaughtEntity.zeckInstance.getMappingsMapperCompat().eventLoop, this.I, runnable);
    }
}
