package gg.zeck.friend;

import gg.zeck.friend.FriendRequest;
import gg.zeck.friend.FriendRequestModel;

public class IncomingFriendRequest
extends FriendRequest {
    public IncomingFriendRequest(FriendRequestModel friendRequestModel) {
        super(friendRequestModel, true);
    }
}

