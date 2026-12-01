package gg.zeck.protocol.event;

import gg.zeck.friend.PartyState;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class GroupCreatedEvent
extends OnlineEvent {
    private final PartyState Y;

    public GroupCreatedEvent(ZeusClient oZ, PartyState wF) {
        super(oZ);
        this.Y = wF;
    }

    public PartyState V() {
        return this.Y;
    }
}

