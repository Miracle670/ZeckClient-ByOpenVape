package gg.zeck.friend.ui;

import gg.zeck.friend.OnlineFriend;
import gg.zeck.friend.ui.PartyMemberRow;
import gg.zeck.friend.ui.PartyMemberStatusComponent;

public class ChatMessagePartyMemberRow
extends PartyMemberRow {
    public ChatMessagePartyMemberRow(OnlineFriend onlineFriend, PartyMemberStatusComponent partyMemberStatusComponent) {
        super(onlineFriend, partyMemberStatusComponent, false);
        this.getAvatar().setVisible(false);
    }
}
