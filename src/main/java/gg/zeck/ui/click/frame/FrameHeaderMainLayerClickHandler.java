package gg.zeck.ui.click.frame;

import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.click.component.GuiClickListener;

public class FrameHeaderMainLayerClickHandler
implements GuiClickListener {
    @Override
    public void onPrimaryClick() {
        ClientSettings.INSTANCE.switchFrameStack(ClientSettings.mainStack);
    }
}
