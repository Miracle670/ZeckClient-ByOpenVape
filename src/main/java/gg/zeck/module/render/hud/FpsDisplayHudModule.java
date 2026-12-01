package gg.zeck.module.render.hud;

import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.ui.click.frame.impl.hud.FpsDisplayHudFrame;

public class FpsDisplayHudModule
extends HudModule {
    public FpsDisplayHudModule() {
        super("FPS", HudModuleGroup.HUD, "fps", FpsDisplayHudFrame.class);
        this.setSuffix("Shows your current frames per second");
    }
}
