package gg.zeck.event.listener;

import gg.zeck.Zeck;
import gg.zeck.event.EventHandler;
import gg.zeck.event.EventListener;
import gg.zeck.event.impl.EventPreRenderTick;
import gg.zeck.event.impl.EventPreTick;
import gg.zeck.friend.ui.OnlinePlayerPreviewComponent;
import gg.zeck.module.none.ClientSettings;
import gg.zeck.utils.render.RenderUtils;

public class ClientSettingsEventForwarder
implements EventListener {
    private ClientSettings clientSettings;


    @EventHandler
    public void onPreRenderTick(EventPreRenderTick eventPreRenderTick) {
        ClientSettings clientSettings = this.getClientSettings();
        if (clientSettings == null) {
            return;
        }
        OnlinePlayerPreviewComponent.instance.onPreRenderTick(eventPreRenderTick);
        RenderUtils.C();
        clientSettings.updateGuiScale();
    }

    private ClientSettings getClientSettings() {
        if (this.clientSettings == null) {
            this.clientSettings = Zeck.INSTANCE.getModManager().getMod(ClientSettings.class);
        }
        return this.clientSettings;
    }

    @EventHandler
    public void onTick(EventPreTick eventPreTick) {
        ClientSettings clientSettings = this.getClientSettings();
        if (clientSettings == null) {
            return;
        }
        clientSettings.onTick();
    }
}

