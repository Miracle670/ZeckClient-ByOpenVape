package gg.zeck.friend;

import gg.zeck.friend.FriendRequest;
import gg.zeck.friend.FriendRequestModel;

public class OutgoingFriendRequest
extends FriendRequest {
    public OutgoingFriendRequest(FriendRequestModel friendRequestModel) {
        super(friendRequestModel, false);
    }
}

