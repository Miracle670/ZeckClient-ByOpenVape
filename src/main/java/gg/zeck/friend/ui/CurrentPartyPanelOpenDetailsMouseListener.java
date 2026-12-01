package gg.zeck.friend.ui;

import gg.zeck.friend.ui.CurrentPartyPanel;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import java.awt.Point;

public class CurrentPartyPanelOpenDetailsMouseListener
implements GuiMouseListener {
    private final CurrentPartyPanel panel;

    public CurrentPartyPanelOpenDetailsMouseListener(CurrentPartyPanel currentPartyPanel) {
        this.panel = currentPartyPanel;
    }

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        CurrentPartyPanel.openDetails(this.panel, point, mouseClickButton);
    }
}
