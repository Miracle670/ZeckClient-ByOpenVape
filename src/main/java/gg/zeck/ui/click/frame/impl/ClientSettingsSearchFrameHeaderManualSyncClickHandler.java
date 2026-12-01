package gg.zeck.ui.click.frame.impl;

import gg.zeck.Zeck;
import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.frame.impl.ClientSettingsSearchFrameHeader;

class ClientSettingsSearchFrameHeaderManualSyncClickHandler
implements GuiClickListener {
    final ClientSettingsSearchFrameHeader z;

    @Override
    public void onPrimaryClick() {
        Zeck.INSTANCE.getSyncThread().requestSave();
        ClientSettingsSearchFrameHeader.F(this.z).setVisible(false);
    }

    ClientSettingsSearchFrameHeaderManualSyncClickHandler(ClientSettingsSearchFrameHeader clientSettingsSearchFrameHeader) {
        this.z = clientSettingsSearchFrameHeader;
    }
}
