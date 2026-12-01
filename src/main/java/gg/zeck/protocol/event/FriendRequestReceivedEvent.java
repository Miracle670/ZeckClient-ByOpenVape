package gg.zeck.protocol.event;

import gg.zeck.friend.FriendRequestModel;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.UserOnlineEvent;

public class FriendRequestReceivedEvent
extends UserOnlineEvent {
    public FriendRequestReceivedEvent(ZeusClient zeusClient, FriendRequestModel friendRequestModel) {
        super(zeusClient, friendRequestModel);
    }
}

