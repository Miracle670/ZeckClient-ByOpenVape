package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MNetworkManager;
import gg.zeck.wrapper.Wrapper;

public class NetworkManager
extends Wrapper {

    public void G(Packet packet) {
        if (ForgeVersion.MC_1_20_6.d()) {
            MNetworkManager.m(NetworkManager.zeckInstance.getMappingsMapperCompat().Do, this.I, packet.getObject(), null, true);
            return;
        }
        MNetworkManager.B(NetworkManager.zeckInstance.getMappingsMapperCompat().Do, this.I, packet.getObject());
    }

    public EntityFishHookState getChannel() {
        return new EntityFishHookState(MNetworkManager.getChannel(NetworkManager.zeckInstance.getMappingsMapperCompat().Do, this.I));
    }

    public NetworkPacketHandle c() {
        return new NetworkPacketHandle(MNetworkManager.U(NetworkManager.zeckInstance.getMappingsMapperCompat().Do, this.I));
    }

    public NetworkManager(Object object) {
        super(object);
    }
}

