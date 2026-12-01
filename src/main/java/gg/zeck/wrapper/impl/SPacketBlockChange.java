package gg.zeck.wrapper.impl;

public class SPacketBlockChange
extends Packet {
    public SPacketBlockChange(Object handle) {
        super(handle);
    }

    public int getLegacyX() {
        return SPacketBlockChange.zeckInstance.getMappings().CN.getLegacyX(this.I);
    }

    public BlockState getBlockState() {
        return new BlockState(SPacketBlockChange.zeckInstance.getMappings().CN.getBlockState(this.I));
    }

    public BlockPos getBlockPosition() {
        return new BlockPos(SPacketBlockChange.zeckInstance.getMappings().CN.getBlockPosition(this.I));
    }

    public int getLegacyY() {
        return SPacketBlockChange.zeckInstance.getMappings().CN.getLegacyY(this.I);
    }

    public int getLegacyZ() {
        return SPacketBlockChange.zeckInstance.getMappings().CN.getLegacyZ(this.I);
    }
}
