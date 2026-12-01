package gg.zeck.protocol.event;

import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class UserDisplayNameChangedEvent
extends OnlineEvent {
    private final long s;
    private final String G;

    public UserDisplayNameChangedEvent(ZeusClient zeusClient, long l, String string) {
        super(zeusClient);
        this.s = l;
        this.G = string;
    }

    public long R() {
        return this.s;
    }

    public String v() {
        return this.G;
    }
}

