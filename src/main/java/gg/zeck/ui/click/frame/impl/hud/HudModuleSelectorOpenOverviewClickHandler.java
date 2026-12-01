package gg.zeck.ui.click.frame.impl.hud;

import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.frame.impl.hud.HudModuleOverviewFrame;
import gg.zeck.ui.click.frame.impl.hud.HudModuleSelectorFrame;

class HudModuleSelectorOpenOverviewClickHandler
implements GuiClickListener {
    @Override
    public void onPrimaryClick() {
        HudModuleOverviewFrame hudModuleOverviewFrame = ClientSettings.getFrame(HudModuleOverviewFrame.class);
        HudModuleSelectorFrame hudModuleSelectorFrame = ClientSettings.getFrame(HudModuleSelectorFrame.class);
        if (hudModuleOverviewFrame == null || hudModuleSelectorFrame == null) {
            return;
        }
        hudModuleOverviewFrame.setVisible(true);
        hudModuleSelectorFrame.setVisible(false);
        hudModuleOverviewFrame.l$src$Z$193vdc5();
        HudModuleSelectorFrame.overviewVisible = true;
        hudModuleOverviewFrame.getModuleList().refreshFavorites();
    }

    HudModuleSelectorOpenOverviewClickHandler() {
    }

}

