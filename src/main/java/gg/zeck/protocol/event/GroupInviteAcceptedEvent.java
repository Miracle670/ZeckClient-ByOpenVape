package gg.zeck.protocol.event;

import gg.zeck.friend.PartyState;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class GroupInviteAcceptedEvent
extends OnlineEvent {
    private final PartyState c;

    public PartyState P() {
        return this.c;
    }

    public GroupInviteAcceptedEvent(ZeusClient oZ, PartyState wF) {
        super(oZ);
        this.c = wF;
    }
}

