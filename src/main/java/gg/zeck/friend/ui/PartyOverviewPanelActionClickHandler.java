package gg.zeck.friend.ui;

import gg.zeck.friend.ui.PartyDetailsPanel;
import gg.zeck.ui.click.component.GuiClickListener;

public class PartyOverviewPanelActionClickHandler
implements GuiClickListener {
    private final PartyDetailsPanel detailsPanel;

    @Override
    public void onPrimaryClick() {
        PartyDetailsPanel.toggleSettingsPopup(this.detailsPanel);
    }

    public PartyOverviewPanelActionClickHandler(PartyDetailsPanel detailsPanel) {
        this.detailsPanel = detailsPanel;
    }
}
