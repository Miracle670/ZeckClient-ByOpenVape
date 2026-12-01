package gg.zeck.ui.click.component;

import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.component.DropdownSelectComponent;
import gg.zeck.ui.click.frame.PopupFrame;
import java.awt.Point;

public class DropdownPopupCloseClickHandler
implements GuiMouseListener {
    final DropdownSelectComponent<?> owner;

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        PopupFrame popupFrame = this.owner.getPopupFrame();
        if (popupFrame != null && !this.owner.t() && !popupFrame.t()) {
            this.owner.togglePopup();
        }
    }


    public DropdownPopupCloseClickHandler(DropdownSelectComponent<?> dropdown) {
        this.owner = dropdown;
    }
}

