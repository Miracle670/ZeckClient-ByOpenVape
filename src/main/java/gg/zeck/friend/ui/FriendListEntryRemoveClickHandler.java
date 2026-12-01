package gg.zeck.friend.ui;

import gg.zeck.Zeck;
import gg.zeck.friend.ExternalFriend;
import gg.zeck.friend.Friend;
import gg.zeck.friend.FriendEntry;
import gg.zeck.friend.ui.FriendListEntryRow;
import gg.zeck.friend.ui.OnlineFriendUiHelper;
import gg.zeck.ui.click.component.GuiClickListener;

public class FriendListEntryRemoveClickHandler
implements GuiClickListener {
    private final FriendEntry friendEntry;
    private final FriendListEntryRow entryRow;

    public FriendListEntryRemoveClickHandler(FriendListEntryRow friendListEntryRow, FriendEntry friendEntry) {
        this.entryRow = friendListEntryRow;
        this.friendEntry = friendEntry;
    }


    @Override
    public void onPrimaryClick() {
        if (this.friendEntry instanceof Friend) {
            Zeck.INSTANCE.getFriendManager().removeFriend((Friend)this.friendEntry);
        } else if (this.friendEntry instanceof ExternalFriend) {
            ExternalFriend externalFriend = (ExternalFriend)this.friendEntry;
            externalFriend.getOnlineFriend().setSyncWithFriends(false);
        }
        OnlineFriendUiHelper.refreshFriendLists();
    }
}

