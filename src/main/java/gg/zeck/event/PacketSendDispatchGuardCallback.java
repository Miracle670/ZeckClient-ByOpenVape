package gg.zeck.event;

import gg.zeck.event.impl.EventPacketSend;
import gg.zeck.utils.network.PacketDispatchGuard;

public class PacketSendDispatchGuardCallback {
    private final EventPacketSend event;

    public PacketSendDispatchGuardCallback(EventPacketSend eventPacketSend) {
        this.event = eventPacketSend;
    }

    public void dispatch(PacketDispatchGuard dispatchGuard) {
        dispatchGuard.o(this.event);
    }
}
