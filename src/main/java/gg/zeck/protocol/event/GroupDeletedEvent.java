package gg.zeck.protocol.event;

import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class GroupDeletedEvent
extends OnlineEvent {
    public GroupDeletedEvent(ZeusClient oZ) {
        super(oZ);
    }
}

