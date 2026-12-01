package gg.zeck.protocol.event;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class PartyLeaderChangedEvent
extends OnlineEvent {
    private final UserModel j;

    public PartyLeaderChangedEvent(ZeusClient oZ, UserModel oj_12) {
        super(oZ);
        this.j = oj_12;
    }

    public UserModel z() {
        return this.j;
    }
}

