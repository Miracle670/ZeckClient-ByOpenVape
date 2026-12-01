package gg.zeck.friend;

import com.google.gson.JsonObject;
import gg.zeck.friend.Friend;
import gg.zeck.friend.FriendEntry;
import gg.zeck.friend.OnlineFriend;

public class ExternalFriend
extends FriendEntry {
    private final OnlineFriend onlineFriend;


    @Override
    public JsonObject toJson() {
        return null;
    }

    @Override
    public String getName() {
        if (this.onlineFriend.isVisible()) {
            return this.onlineFriend.getMinecraftUsername();
        }
        return "";
    }

    @Override
    public boolean isPersistent() {
        return false;
    }

    public OnlineFriend getOnlineFriend() {
        return this.onlineFriend;
    }

    @Override
    public Friend loadJson(JsonObject jsonObject) {
        return null;
    }

    public ExternalFriend(OnlineFriend onlineFriend) {
        this.onlineFriend = onlineFriend;
    }
}

