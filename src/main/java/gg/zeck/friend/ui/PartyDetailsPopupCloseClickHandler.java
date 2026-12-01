package gg.zeck.friend.ui;

import gg.zeck.friend.ui.CurrentPartyPanel;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.click.component.GuiClickListener;

public class PartyDetailsPopupCloseClickHandler
implements GuiClickListener {
    private final CurrentPartyPanel panel;

    @Override
    public void onPrimaryClick() {
        ClientSettings.removePopup(CurrentPartyPanel.getDetailsPopup(this.panel));
        CurrentPartyPanel.setDetailsPanel(this.panel, null);
        CurrentPartyPanel.setDetailsPopup(this.panel, null);
    }

    public PartyDetailsPopupCloseClickHandler(CurrentPartyPanel panel) {
        this.panel = panel;
    }
}
