package gg.zeck.module.render.hud;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventFogDensity;
import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.wrapper.impl.EntityPlayerSP;
import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.Minecraft;

public class NoFogHudModule
extends HudModule {
    @EventHandler
    public void onFogDensity(EventFogDensity event) {
        EntityPlayerSP player = Minecraft.thePlayer();
        if (player.isNull()) {
            return;
        }
        if (!player.h$src$Z$ftwoya()) {
            return;
        }
        event.setCancelled(true);
        if (ForgeVersion.MC_1_16_5.d()) {
            event.setDensity(0.01f);
        }
    }


    public NoFogHudModule() {
        super("Clear Water", HudModuleGroup.GAME, "clearwater");
        this.setSuffix("Makes water clear when under water");
    }
}

