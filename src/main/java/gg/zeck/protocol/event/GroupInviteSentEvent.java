package gg.zeck.protocol.event;

import gg.zeck.friend.OnlineFriend;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class GroupInviteSentEvent
extends OnlineEvent {
    private final OnlineFriend I;

    public GroupInviteSentEvent(ZeusClient oZ, OnlineFriend yS) {
        super(oZ);
        this.I = yS;
    }

    public OnlineFriend n() {
        return this.I;
    }
}

