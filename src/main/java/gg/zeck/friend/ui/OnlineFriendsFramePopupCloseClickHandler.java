package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineFriendsFrame;
import gg.zeck.ui.click.component.GuiClickListener;

public class OnlineFriendsFramePopupCloseClickHandler
implements GuiClickListener {
    private final OnlineFriendsFrame friendsFrame;

    @Override
    public void onPrimaryClick() {
        OnlineFriendsFrame.toggleFriendRequestsPopup(this.friendsFrame);
    }

    public OnlineFriendsFramePopupCloseClickHandler(OnlineFriendsFrame onlineFriendsFrame) {
        this.friendsFrame = onlineFriendsFrame;
    }
}
