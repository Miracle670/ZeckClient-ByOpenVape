package gg.zeck.ui.click.frame.impl;

import gg.zeck.module.none.ClientSettings;
import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.frame.impl.ClientSettingsSearchFrame;

public class ClientSettingsSearchFrameClassOpenClickHandler
implements GuiClickListener {
    private final Class F;
    final ClientSettingsSearchFrame K;

    public Class p() {
        return this.F;
    }

    public ClientSettingsSearchFrameClassOpenClickHandler(ClientSettingsSearchFrame clientSettingsSearchFrame, Class clazz) {
        this.K = clientSettingsSearchFrame;
        this.F = clazz;
    }

    @Override
    public void onPrimaryClick() {
        ClientSettings.showFrame(this.F);
    }
}
