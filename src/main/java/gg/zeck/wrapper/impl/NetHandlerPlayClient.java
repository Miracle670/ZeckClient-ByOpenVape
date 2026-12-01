package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MNetHandlerPlayClient;

public class NetHandlerPlayClient
extends NetworkPacketHandle {
    public void handleEntityTeleport(SPacketEntity teleportPacket) {
        MNetHandlerPlayClient.handleEntityTeleport(NetHandlerPlayClient.zeckInstance.getMappingsMapperCompat().netHandlerPlayClient, this.I, teleportPacket.getObject());
    }

    public NetHandlerPlayClient(Object handle) {
        super(handle);
    }
}
