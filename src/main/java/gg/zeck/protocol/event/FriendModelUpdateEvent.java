package gg.zeck.protocol.event;

import gg.zeck.friend.FriendModel;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEventPayloadBase;

public class FriendModelUpdateEvent
extends OnlineEventPayloadBase {
    private final FriendModel P;

    public FriendModelUpdateEvent(ZeusClient zeusClient, FriendModel friendModel) {
        super(zeusClient, friendModel.getUser());
        this.P = friendModel;
    }

    public FriendModel q() {
        return this.P;
    }
}
