package gg.zeck.wrapper.impl;

public class SPacketEntity
extends Packet {
    public int getZ() {
        if (ForgeVersion.MC_1_21_4.d()) {
            PositionMoveRotation change = this.getChange();
            return (int)change.getPosition().getZ();
        }
        return SPacketEntity.zeckInstance.getMappingsMapperCompat().qR.getZ(this.I);
    }

    public SPacketEntity(Object handle) {
        super(handle);
    }

    public int getX() {
        if (ForgeVersion.MC_1_21_4.d()) {
            PositionMoveRotation change = this.getChange();
            return (int)change.getPosition().getX();
        }
        return SPacketEntity.zeckInstance.getMappingsMapperCompat().qR.getX(this.I);
    }

    public byte getYaw() {
        if (ForgeVersion.MC_1_21_4.d()) {
            PositionMoveRotation change = this.getChange();
            return (byte)change.getYaw();
        }
        return SPacketEntity.zeckInstance.getMappingsMapperCompat().qR.getYaw(this.I);
    }

    public int getY() {
        if (ForgeVersion.MC_1_21_4.d()) {
            PositionMoveRotation change = this.getChange();
            return (int)change.getPosition().getY();
        }
        return SPacketEntity.zeckInstance.getMappingsMapperCompat().qR.getY(this.I);
    }

    public byte getPitch() {
        if (ForgeVersion.MC_1_21_4.d()) {
            PositionMoveRotation change = this.getChange();
            return (byte)change.getPitch();
        }
        return SPacketEntity.zeckInstance.getMappingsMapperCompat().qR.getPitch(this.I);
    }

    public PositionMoveRotation getChange() {
        return new PositionMoveRotation(SPacketEntity.zeckInstance.getMappingsMapperCompat().qR.getChange(this.I));
    }

    public int getEntityId() {
        return SPacketEntity.zeckInstance.getMappingsMapperCompat().qR.getEntityId(this.I);
    }
}
