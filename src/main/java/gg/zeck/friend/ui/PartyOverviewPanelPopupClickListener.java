package gg.zeck.friend.ui;

import gg.zeck.friend.ui.PartyDetailsPanel;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import java.awt.Point;

public class PartyOverviewPanelPopupClickListener
implements GuiMouseListener {
    private final PartyDetailsPanel detailsPanel;

    public PartyOverviewPanelPopupClickListener(PartyDetailsPanel detailsPanel) {
        this.detailsPanel = detailsPanel;
    }

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        PartyDetailsPanel.openMembersPopup(this.detailsPanel);
    }
}
