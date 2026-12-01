package gg.zeck.event.listener;

import gg.zeck.config.ClientSettings;
import gg.zeck.event.EventHandler;
import gg.zeck.event.EventListener;
import gg.zeck.event.EventPriority;
import gg.zeck.event.impl.EventPacketSend;
import gg.zeck.wrapper.impl.Packet;
import gg.zeck.wrapper.impl.UseEntityPacketBridge;

public class ZeckShutdownEventListener
implements EventListener {

    @EventHandler(priority=EventPriority.LOWEST)
    public void onPacketSend(EventPacketSend eventPacketSend) {
        UseEntityPacketBridge useEntityPacketBridge;
        int entityId;
        Packet packet = eventPacketSend.getPacket();
        if (UseEntityPacketBridge.isUseEntityPacket(packet) && ClientSettings.isReservedEntityId(entityId = (useEntityPacketBridge = new UseEntityPacketBridge(packet.getObject())).getEntityId())) {
            eventPacketSend.setCancelled(true);
        }
    }
}

