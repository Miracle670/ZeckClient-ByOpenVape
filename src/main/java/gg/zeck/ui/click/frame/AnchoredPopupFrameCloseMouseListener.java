package gg.zeck.ui.click.frame;

import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.frame.AnchoredPopupFrame;
import java.awt.Point;

class AnchoredPopupFrameCloseMouseListener
implements GuiMouseListener {
    final AnchoredPopupFrame O;


    AnchoredPopupFrameCloseMouseListener(AnchoredPopupFrame anchoredPopupFrame) {
        this.O = anchoredPopupFrame;
    }

    @Override
    public void g(Point point, MouseClickButton uA) {
        ClientSettings.removePopup(this.O);
        Runnable runnable = AnchoredPopupFrame.b(this.O);
        if (runnable != null) {
            runnable.run();
        }
    }
}

