package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OutgoingFriendRequestRow;
import gg.zeck.ui.click.component.GuiClickListener;

public class OutgoingFriendRequestCancelClickHandler
implements GuiClickListener {
    final OutgoingFriendRequestRow row;

    public OutgoingFriendRequestCancelClickHandler(OutgoingFriendRequestRow row) {
        this.row = row;
    }

    @Override
    public void onPrimaryClick() {
        OutgoingFriendRequestRow.cancel(this.row);
    }
}
