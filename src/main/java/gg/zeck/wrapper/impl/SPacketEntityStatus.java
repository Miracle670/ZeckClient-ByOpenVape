package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class SPacketEntityStatus
extends Wrapper {
    public byte getLogicOpcode() {
        return SPacketEntityStatus.zeckInstance.getMappingsMapperCompat().RO.getLogicOpcode(this.I);
    }

    public int getEntityId() {
        return SPacketEntityStatus.zeckInstance.getMappingsMapperCompat().RO.getEntityId(this.I);
    }

    public SPacketEntityStatus(Object handle) {
        super(handle);
    }
}
