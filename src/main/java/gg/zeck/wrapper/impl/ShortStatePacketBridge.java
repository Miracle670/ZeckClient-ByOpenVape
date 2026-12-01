package gg.zeck.wrapper.impl;

import gg.zeck.Zeck;
import gg.zeck.wrapper.impl.Packet;

public class ShortStatePacketBridge
extends Packet {
    public short getTransactionId() {
        return Zeck.INSTANCE.getMappingsMapperCompat().F.getTransactionId(this.I);
    }

    public ShortStatePacketBridge(Object handle) {
        super(handle);
    }
}
