package gg.zeck.protocol.event;

import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class FriendRequestRemovedEvent
extends OnlineEvent {
    private final long g;

    public long v() {
        return this.g;
    }

    public FriendRequestRemovedEvent(ZeusClient oZ, long l) {
        super(oZ);
        this.g = l;
    }
}

