package gg.zeck.ui.click.component.gui;

import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.component.PopupMenuButtonComponent;
import java.awt.Point;

public class InteractivePopupOutsideCloseMouseListener
implements GuiMouseListener {
    final PopupMenuButtonComponent owner;

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        if (!this.owner.t() && !this.owner.getPopupFrame().t()) {
            this.owner.togglePopup();
        }
    }


    public InteractivePopupOutsideCloseMouseListener(PopupMenuButtonComponent popupMenuButtonComponent) {
        this.owner = popupMenuButtonComponent;
    }
}

