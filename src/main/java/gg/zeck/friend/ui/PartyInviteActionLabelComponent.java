package gg.zeck.friend.ui;

import gg.zeck.friend.ui.PartyInviteFriendRowComponent;
import gg.zeck.ui.click.component.gui.AnimatedCenteredTextLabelComponent;
import java.awt.Color;

public class PartyInviteActionLabelComponent
extends AnimatedCenteredTextLabelComponent {
    private final PartyInviteFriendRowComponent row;

    @Override
    public double C() {
        return 8.0;
    }

    @Override
    public double x() {
        return this.getDefaultFontRenderer().N(this.getText()) + 3.0;
    }

    public PartyInviteActionLabelComponent(PartyInviteFriendRowComponent partyInviteFriendRowComponent, String string, Color color) {
        super(string, color);
        this.row = partyInviteFriendRowComponent;
    }
}
