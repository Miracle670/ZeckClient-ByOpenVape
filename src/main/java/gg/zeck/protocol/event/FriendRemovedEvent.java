package gg.zeck.protocol.event;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEventPayloadBase;

public class FriendRemovedEvent
extends OnlineEventPayloadBase {
    public FriendRemovedEvent(ZeusClient zeusClient, UserModel userModel) {
        super(zeusClient, userModel);
    }
}

