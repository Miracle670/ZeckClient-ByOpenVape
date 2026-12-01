package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class CPacketUseEntity
extends Wrapper {
    private CPacketUseEntity(Object handle) {
        super(handle);
    }

    public static CPacketUseEntity attack() {
        return new CPacketUseEntity(CPacketUseEntity.zeckInstance.getMappingsMapperCompat().Ra.getAttackAction());
    }

    public static CPacketUseEntity interactAt() {
        return new CPacketUseEntity(CPacketUseEntity.zeckInstance.getMappingsMapperCompat().Ra.getInteractAtAction());
    }

    public static CPacketUseEntity interact() {
        return new CPacketUseEntity(CPacketUseEntity.zeckInstance.getMappingsMapperCompat().Ra.getInteractAction());
    }

    public CPacketUseEntity(Object handle, CPacketUseEntityActionConstructorMarker constructorMarker) {
        this(handle);
    }
}
