package gg.zeck.friend.ui;

import gg.zeck.friend.ui.IncomingFriendRequestRow;
import gg.zeck.ui.click.component.GuiClickListener;

public class IncomingFriendRequestDeclineClickHandler
implements GuiClickListener {
    final IncomingFriendRequestRow row;

    public IncomingFriendRequestDeclineClickHandler(IncomingFriendRequestRow row) {
        this.row = row;
    }

    @Override
    public void onPrimaryClick() {
        IncomingFriendRequestRow.decline(this.row);
    }
}
