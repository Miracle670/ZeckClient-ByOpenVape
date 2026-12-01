package gg.zeck.module.utility.inventory.cleaner.ui;

import gg.zeck.module.none.ClientSettings;
import gg.zeck.module.utility.inventory.cleaner.ui.MaterialFilterSelectionList;
import gg.zeck.ui.click.GuiMouseListener;
import gg.zeck.ui.click.MouseClickButton;
import gg.zeck.ui.click.frame.AnchoredPopupFrame;
import java.awt.Point;

class MaterialFilterSelectionListClosePopupMouseListener
implements GuiMouseListener {
    final AnchoredPopupFrame popup;

    MaterialFilterSelectionListClosePopupMouseListener(MaterialFilterSelectionList materialFilterSelectionList, AnchoredPopupFrame anchoredPopupFrame) {
        this.popup = anchoredPopupFrame;
    }

    @Override
    public void g(Point point, MouseClickButton mouseClickButton) {
        if (!this.popup.w$src$Z$e457mb() && !this.popup.D$src$Lgg_zeck_ui_click_component_GuiComponent_$srx612().w$src$Z$e457mb()) {
            ClientSettings.removePopup(this.popup);
        }
    }

}

