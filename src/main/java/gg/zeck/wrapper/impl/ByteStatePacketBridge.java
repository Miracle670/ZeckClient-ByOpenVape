package gg.zeck.wrapper.impl;

public class ByteStatePacketBridge
extends Packet {
    public ByteStatePacketBridge(Object handle) {
        super(handle);
    }

    public byte getHeadYaw() {
        return ByteStatePacketBridge.zeckInstance.getMappingsMapperCompat().hy.getHeadYaw(this.I);
    }
}
