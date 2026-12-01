package gg.zeck.friend.ui;

import gg.zeck.Zeck;
import gg.zeck.friend.IncomingFriendRequest;
import gg.zeck.friend.ui.FriendRequestRow;
import gg.zeck.friend.ui.IncomingFriendRequestAcceptClickHandler;
import gg.zeck.friend.ui.IncomingFriendRequestDeclineClickHandler;

public class IncomingFriendRequestRow
extends FriendRequestRow {
    private final IncomingFriendRequest request;

    public static void accept(IncomingFriendRequestRow row) {
        row.acceptRequest();
    }

    public IncomingFriendRequestRow(IncomingFriendRequest incomingFriendRequest) {
        super(incomingFriendRequest, null);
        this.request = incomingFriendRequest;
        this.getAddButton().addClickListener(new IncomingFriendRequestAcceptClickHandler(this));
        this.getActionPanel().h(this.getAddButton(), new Object[0]);
        this.getCloseButton().addClickListener(new IncomingFriendRequestDeclineClickHandler(this));
    }

    private void declineRequest() {
        Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().declineIncomingRequest(this.request);
    }

    private void acceptRequest() {
        Zeck.INSTANCE.getOnlineManager().getFriendRequestManager().acceptIncomingRequest(this.request);
    }

    public static void decline(IncomingFriendRequestRow row) {
        row.declineRequest();
    }
}
