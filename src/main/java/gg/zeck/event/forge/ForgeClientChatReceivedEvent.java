package gg.zeck.event.forge;

import gg.zeck.event.EventHandler;
import gg.zeck.event.EventListener;
import gg.zeck.event.EventPriority;
import gg.zeck.event.impl.EventChat;
import gg.zeck.event.impl.EventPacketReceive;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.wrapper.impl.ClientChatReceivedEvent;
import gg.zeck.wrapper.impl.ForgeVersion;

public class ForgeClientChatReceivedEvent
implements EventListener {

    @EventHandler(priority=EventPriority.LOW)
    public void onPacketReceive(EventPacketReceive eventPacketReceive) {
        if (!eventPacketReceive.getPacket().isInstance(MappedClasses.Zu)) {
            return;
        }
        if (ForgeVersion.MC_1_20_6.d()) {
            return;
        }
        ClientChatReceivedEvent clientChatReceivedEvent = new ClientChatReceivedEvent(eventPacketReceive.getPacket().getObject());
        EventChat eventChat = new EventChat(clientChatReceivedEvent.P());
        eventChat.fire();
        if (eventChat.isCanceled()) {
            eventPacketReceive.setCancelled(true);
        } else {
            clientChatReceivedEvent.t(eventChat.getMessage());
        }
    }
}

