package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class CPacketUseEntityAction
extends Wrapper {
    private CPacketUseEntityAction(Object handle) {
        super(handle);
    }

    public CPacketUseEntityAction(Object handle, CPacketUseEntityActionConstructorMarker constructorMarker) {
        this(handle);
    }

    public CPacketUseEntity getType() {
        return new CPacketUseEntity(CPacketUseEntityAction.zeckInstance.getMappingsMapperCompat().qz.getType(this.I), null);
    }
}
