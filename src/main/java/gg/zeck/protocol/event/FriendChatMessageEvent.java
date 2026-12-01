package gg.zeck.protocol.event;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class FriendChatMessageEvent
extends OnlineEvent {
    private final String t;
    private final UserModel q;

    public UserModel U() {
        return this.q;
    }

    public String g() {
        return this.t;
    }

    public FriendChatMessageEvent(ZeusClient oZ, UserModel oj_12, String string) {
        super(oZ);
        this.q = oj_12;
        this.t = string;
    }
}

