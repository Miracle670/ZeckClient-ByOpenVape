package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineFriendListEntry;
import gg.zeck.ui.click.component.GuiClickListener;

public class OnlineFriendListEntryOpenPopupClickHandler
implements GuiClickListener {
    private final OnlineFriendListEntry entry;

    @Override
    public void onPrimaryClick() {
        OnlineFriendListEntry.openPopup(this.entry);
    }

    public OnlineFriendListEntryOpenPopupClickHandler(OnlineFriendListEntry entry) {
        this.entry = entry;
    }
}
