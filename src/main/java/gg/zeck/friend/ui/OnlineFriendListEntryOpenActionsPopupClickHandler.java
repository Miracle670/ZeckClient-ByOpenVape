package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineFriendListEntry;
import gg.zeck.ui.click.component.GuiClickListener;

public class OnlineFriendListEntryOpenActionsPopupClickHandler
implements GuiClickListener {
    private final OnlineFriendListEntry entry;

    public OnlineFriendListEntryOpenActionsPopupClickHandler(OnlineFriendListEntry onlineFriendListEntry) {
        this.entry = onlineFriendListEntry;
    }

    @Override
    public void onPrimaryClick() {
        OnlineFriendListEntry.openPopup(this.entry);
    }
}
