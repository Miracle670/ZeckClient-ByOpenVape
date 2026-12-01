package gg.zeck.ui.click.frame.impl.profile;

import gg.zeck.manager.client.PublicProfileManager;
import gg.zeck.runtime.NativeBridge;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.frame.impl.profile.PublicProfileOwnerDetailsPanel;
import java.awt.Point;

class PublicProfileOwnerShareCodeCopyClickHandler
implements GuiMouseListener {
    private static final String SUCCESS_MESSAGE = "Copied share code to clipboard!";
    private final PublicProfileOwnerDetailsPanel ownerDetailsPanel;

    PublicProfileOwnerShareCodeCopyClickHandler(PublicProfileOwnerDetailsPanel publicProfileOwnerDetailsPanel) {
        this.ownerDetailsPanel = publicProfileOwnerDetailsPanel;
    }

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        NativeBridge.cpy(this.ownerDetailsPanel.getShareCode());
        PublicProfileManager.showInfo(SUCCESS_MESSAGE);
    }
}
