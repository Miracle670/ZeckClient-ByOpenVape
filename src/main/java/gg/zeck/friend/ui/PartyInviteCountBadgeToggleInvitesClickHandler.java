package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineFriendUiHelper;
import gg.zeck.friend.ui.PartyInviteCountBadge;
import gg.zeck.ui.click.component.GuiClickListener;

class PartyInviteCountBadgeToggleInvitesClickHandler
implements GuiClickListener {
    private final PartyInviteCountBadge badge;

    @Override
    public void onPrimaryClick() {
        OnlineFriendUiHelper.findOnlineFriendsFrame(this.badge).getPartyInvitesPanel().toggleExpanded();
    }

    PartyInviteCountBadgeToggleInvitesClickHandler(PartyInviteCountBadge partyInviteCountBadge) {
        this.badge = partyInviteCountBadge;
    }
}
