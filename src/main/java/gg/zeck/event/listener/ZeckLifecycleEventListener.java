package gg.zeck.event.listener;

import gg.zeck.event.EventHandler;
import gg.zeck.event.EventListener;
import gg.zeck.event.impl.EventPacketReceive;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.wrapper.impl.PlayerEventNameFormat;

public class ZeckLifecycleEventListener
implements EventListener {

    @EventHandler
    public void onPacketReceive(EventPacketReceive eventPacketReceive) {
        PlayerEventNameFormat resourcePackPacket;
        String resourcePackUrl;
        if (eventPacketReceive.getPacket().isInstance(MappedClasses.l3) && (resourcePackUrl = (resourcePackPacket = new PlayerEventNameFormat(eventPacketReceive.getPacket())).getUrl()).contains("zeckclient")) {
            resourcePackPacket.setUrl(resourcePackUrl.replace("zeckclient", "-"));
        }
    }
}

