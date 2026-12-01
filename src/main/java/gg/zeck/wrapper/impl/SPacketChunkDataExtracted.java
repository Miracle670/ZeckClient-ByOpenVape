package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class SPacketChunkDataExtracted
extends Wrapper {
    public SPacketChunkDataExtracted(Object handle) {
        super(handle);
    }

    public int getDataSize() {
        return SPacketChunkDataExtracted.zeckInstance.getMappings().b.getDataSize(this.I);
    }

    public byte[] getData() {
        return SPacketChunkDataExtracted.zeckInstance.getMappings().b.getData(this.I);
    }
}
