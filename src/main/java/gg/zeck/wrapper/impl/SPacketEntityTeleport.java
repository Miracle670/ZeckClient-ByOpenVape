package gg.zeck.wrapper.impl;

public class SPacketEntityTeleport
extends Packet {
    public SPacketEntityTeleport(Object handle) {
        super(handle);
    }

    public int getZ() {
        return SPacketEntityTeleport.zeckInstance.getMappings().qH.getZ(this.I);
    }

    public byte getYaw() {
        return SPacketEntityTeleport.zeckInstance.getMappings().qH.getYaw(this.I);
    }

    public byte getPitch() {
        return SPacketEntityTeleport.zeckInstance.getMappings().qH.getPitch(this.I);
    }

    public int getY() {
        return SPacketEntityTeleport.zeckInstance.getMappings().qH.getY(this.I);
    }

    public int getEntityId() {
        return SPacketEntityTeleport.zeckInstance.getMappings().qH.getEntityId(this.I);
    }

    public int getX() {
        return SPacketEntityTeleport.zeckInstance.getMappings().qH.getX(this.I);
    }
}
