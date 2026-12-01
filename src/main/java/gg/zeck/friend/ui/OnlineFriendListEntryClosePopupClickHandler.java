package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineFriendListEntry;
import gg.zeck.ui.click.component.GuiClickListener;

public class OnlineFriendListEntryClosePopupClickHandler
implements GuiClickListener {
    private final OnlineFriendListEntry entry;

    @Override
    public void onPrimaryClick() {
        OnlineFriendListEntry.closePopup(this.entry);
    }

    public OnlineFriendListEntryClosePopupClickHandler(OnlineFriendListEntry entry) {
        this.entry = entry;
    }
}
