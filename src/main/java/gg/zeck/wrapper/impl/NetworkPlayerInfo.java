package gg.zeck.wrapper.impl;

public class NetworkPlayerInfo
extends Packet {
    public PositionMoveRotation getValues() {
        return new PositionMoveRotation(NetworkPlayerInfo.zeckInstance.getMappingsMapperCompat().RH.getValues(this.I));
    }

    public NetworkPlayerInfo(Object handle) {
        super(handle);
    }

    public int getEntityId() {
        return NetworkPlayerInfo.zeckInstance.getMappingsMapperCompat().RH.getEntityId(this.I);
    }
}
