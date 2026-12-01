package gg.zeck.ui.click.frame.impl.hud;

import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.frame.impl.hud.HudModuleFrameBase;

public class HudModuleFrameBaseCloseClickHandler
implements GuiClickListener {
    private final HudModuleFrameBase frame;

    @Override
    public void onPrimaryClick() {
        this.frame.openAnchoredSettings();
    }

    public HudModuleFrameBaseCloseClickHandler(HudModuleFrameBase hudModuleFrameBase) {
        this.frame = hudModuleFrameBase;
    }
}
