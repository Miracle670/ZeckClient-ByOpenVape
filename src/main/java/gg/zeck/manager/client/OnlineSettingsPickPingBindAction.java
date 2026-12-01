package gg.zeck.manager.client;

import gg.zeck.friend.ping.PingManager;
import gg.zeck.manager.client.OnlineSettings;
import gg.zeck.unmap.Bendable;

class OnlineSettingsPickPingBindAction
extends Bendable {
    final OnlineSettings settings;

    OnlineSettingsPickPingBindAction(OnlineSettings onlineSettings) {
        this.settings = onlineSettings;
    }

    @Override
    public String getDisplayText() {
        return null;
    }

    @Override
    public void onBindActivated() {
        PingManager.INSTANCE.onEnable();
    }

    @Override
    public boolean isActive() {
        return false;
    }
}
