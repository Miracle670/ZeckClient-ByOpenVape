package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineFriendsFrame;
import gg.zeck.ui.click.component.GuiClickListener;

public class OnlineFriendsFrameConditionalPopupCloseClickHandler
implements GuiClickListener {
    private final OnlineFriendsFrame friendsFrame;

    @Override
    public void onPrimaryClick() {
        if (OnlineFriendsFrame.getFriendRequestsPopup(this.friendsFrame) != null) {
            OnlineFriendsFrame.toggleFriendRequestsPopup(this.friendsFrame);
        }
    }


    public OnlineFriendsFrameConditionalPopupCloseClickHandler(OnlineFriendsFrame onlineFriendsFrame) {
        this.friendsFrame = onlineFriendsFrame;
    }
}

