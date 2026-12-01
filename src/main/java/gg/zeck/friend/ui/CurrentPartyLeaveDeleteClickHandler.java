package gg.zeck.friend.ui;

import gg.zeck.friend.ui.CurrentPartyPanel;
import gg.zeck.ui.click.component.GuiClickListener;

public class CurrentPartyLeaveDeleteClickHandler
implements GuiClickListener {
    private final CurrentPartyPanel panel;

    public CurrentPartyLeaveDeleteClickHandler(CurrentPartyPanel panel) {
        this.panel = panel;
    }

    @Override
    public void onPrimaryClick() {
        CurrentPartyPanel.performLeaveOrDisband(this.panel);
    }
}
