package gg.zeck.protocol.event;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class PartyInviteReceivedEvent
extends OnlineEvent {
    private final UserModel R;

    public UserModel R() {
        return this.R;
    }

    public PartyInviteReceivedEvent(ZeusClient zeusClient, UserModel userModel) {
        super(zeusClient);
        this.R = userModel;
    }
}

