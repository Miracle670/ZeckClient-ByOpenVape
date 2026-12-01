package gg.zeck.config;

import gg.zeck.Zeck;
import gg.zeck.config.ClientSettings;
import gg.zeck.unmap.BindChangeListener;

class ClientSettingsBindChangeListener
implements BindChangeListener {
    final ClientSettings clientSettings;

    ClientSettingsBindChangeListener(ClientSettings clientSettings) {
        this.clientSettings = clientSettings;
    }

    @Override
    public void onBindChanged() {
        Zeck.INSTANCE.getFriendManager().toggleCrosshairTarget();
    }
}
