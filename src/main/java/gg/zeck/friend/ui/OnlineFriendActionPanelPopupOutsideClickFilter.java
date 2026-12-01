package gg.zeck.friend.ui;

import gg.zeck.friend.ui.OnlineFriendActionPanel;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.frame.PopupFrame;
import java.awt.Point;

public class OnlineFriendActionPanelPopupOutsideClickFilter
implements GuiMouseListener {
    private final OnlineFriendActionPanel actionPanel;
    private final PopupFrame popupFrame;


    @Override
    public boolean Q(Point point) {
        if (this.actionPanel.L$src$Lgg_zeck_ui_click_frame_Frame_$1djx6sa().getBounds().R(point) && !this.popupFrame.getBounds().R(point)) {
            return true;
        }
        return GuiMouseListener.super.Q(point);
    }

    public OnlineFriendActionPanelPopupOutsideClickFilter(OnlineFriendActionPanel onlineFriendActionPanel, PopupFrame popupFrame) {
        this.actionPanel = onlineFriendActionPanel;
        this.popupFrame = popupFrame;
    }
}

