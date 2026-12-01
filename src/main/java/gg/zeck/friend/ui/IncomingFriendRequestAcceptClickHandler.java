package gg.zeck.friend.ui;

import gg.zeck.friend.ui.IncomingFriendRequestRow;
import gg.zeck.ui.click.component.GuiClickListener;

public class IncomingFriendRequestAcceptClickHandler
implements GuiClickListener {
    final IncomingFriendRequestRow row;

    @Override
    public void onPrimaryClick() {
        IncomingFriendRequestRow.accept(this.row);
    }

    public IncomingFriendRequestAcceptClickHandler(IncomingFriendRequestRow row) {
        this.row = row;
    }
}
