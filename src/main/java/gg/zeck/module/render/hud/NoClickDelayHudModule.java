package gg.zeck.module.render.hud;

import gg.zeck.config.ClientSettings;
import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventPreTick;
import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.Minecraft;

public class NoClickDelayHudModule
extends HudModule {
    public NoClickDelayHudModule() {
        super("NoClickDelay", HudModuleGroup.GAME, "no_click_delay2");
        this.setSuffix("Removes the click delay that normally occurs after missing an attack");
    }

    @EventHandler
    public void onTick(EventPreTick event) {
        if (ForgeVersion.MC_1_8_9.d() && ClientSettings.isAttackButtonDown() && Minecraft.currentScreen().isNull()) {
            Minecraft.r(0);
        }
    }

}

