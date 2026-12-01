package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineActivitySettingsFrame;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import java.awt.Point;

public class OnlineActivityPanelRefreshClickHandler
implements GuiMouseListener {
    private final OnlineActivitySettingsFrame settingsFrame;

    public OnlineActivityPanelRefreshClickHandler(OnlineActivitySettingsFrame onlineActivitySettingsFrame) {
        this.settingsFrame = onlineActivitySettingsFrame;
    }

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        if (mouseClickButton != MouseClickButton.LEFT_CLICK) {
            return;
        }
        OnlineActivitySettingsFrame.getActivityListPanel(this.settingsFrame).requestRefresh();
    }

}

