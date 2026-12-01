package gg.zeck.friend;

import gg.zeck.friend.OnlineFriend;

public class PartyInvite {
    private final OnlineFriend inviter;

    public PartyInvite(OnlineFriend inviter) {
        this.inviter = inviter;
    }

    public OnlineFriend getInviter() {
        return this.inviter;
    }
}
