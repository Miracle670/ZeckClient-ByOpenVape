package gg.zeck.status;

import gg.zeck.Zeck;
import gg.zeck.module.none.TextGuiSettings;
import gg.zeck.runtime.NativeBridge;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.utils.TimerUtil;
import gg.zeck.wrapper.impl.Minecraft;
import gg.zeck.wrapper.impl.ServerData;

public class NativePresenceUpdater {
    private final TimerUtil updateTimer = new TimerUtil();
    private static GuiComponent[] controlFlowMarker;
    private String lastServerDescription;
    private String lastClientDescription;

    public void updatePresence(boolean enabled) {
        if (!this.updateTimer.hasTimeElapsed(1000L)) {
            return;
        }
        this.updateTimer.reset();
        if (!enabled) {
            NativeBridge.updc(null, null);
            return;
        }
        ServerData serverData = Minecraft.H();
        String serverDescription = "Not in a server";
        if (serverData.isNotNull()) {
            serverDescription = "Playing legit on " + serverData.getServerIp();
        }
        String clientDescription = Zeck.INSTANCE.getModManager().getMod(TextGuiSettings.class).getEnabledModuleNames();
        if (clientDescription.length() >= 128) {
            clientDescription = clientDescription.substring(0, 128);
        }
        if (!serverDescription.equals(this.lastServerDescription)
                || !this.lastClientDescription.equals(clientDescription)) {
            NativeBridge.updc(serverDescription, clientDescription);
        }
        this.lastServerDescription = serverDescription;
        this.lastClientDescription = clientDescription;
    }

    static {
        NativePresenceUpdater.setControlFlowMarker(new GuiComponent[5]);
    }


    public static void setControlFlowMarker(GuiComponent[] marker) {
        controlFlowMarker = marker;
    }

    public static GuiComponent[] getControlFlowMarker() {
        return controlFlowMarker;
    }
}

