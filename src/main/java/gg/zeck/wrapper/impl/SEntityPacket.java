package gg.zeck.wrapper.impl;

public class SEntityPacket
extends Packet {
    public int getDeltaY() {
        return SEntityPacket.zeckInstance.getMappingsMapperCompat().qC.getDeltaY(this.I);
    }

    public int getDeltaZ() {
        return SEntityPacket.zeckInstance.getMappingsMapperCompat().qC.getDeltaZ(this.I);
    }

    public Entity getEntity(World world) {
        return new Entity(SEntityPacket.zeckInstance.getMappingsMapperCompat().qC.getEntity(this.I, world.getObject()));
    }

    public SEntityPacket(Object handle) {
        super(handle);
    }

    public int getDeltaX() {
        return SEntityPacket.zeckInstance.getMappingsMapperCompat().qC.getDeltaX(this.I);
    }
}

