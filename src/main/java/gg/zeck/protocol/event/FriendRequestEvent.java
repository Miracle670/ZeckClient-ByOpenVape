package gg.zeck.protocol.event;

import gg.zeck.friend.UserModel;
import gg.zeck.protocol.ZeusClient;
import gg.zeck.protocol.event.OnlineEvent;

public class FriendRequestEvent
extends OnlineEvent {
    private static int y;
    private final UserModel k;

    public static void i(int n) {
        y = n;
    }

    public static int R() {
        int n = FriendRequestEvent.c();
        if (n == 0) {
            return 36;
        }
        return 0;
    }


    public FriendRequestEvent(ZeusClient oZ, UserModel oj_12) {
        super(oZ);
        this.k = oj_12;
    }

    public static int c() {
        return y;
    }

    public UserModel f() {
        return this.k;
    }

    static {
        if (FriendRequestEvent.R() == 0) {
            FriendRequestEvent.i(18);
        }
    }
}

