package gg.zeck.module.render.hud;

import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.ui.click.frame.impl.hud.HudModuleCategoryConfigFrame;

public class HudModuleCategoryEntry
extends HudModule {
    public HudModuleCategoryEntry() {
        super("Cooldown", HudModuleGroup.HUD, "cooldowns", HudModuleCategoryConfigFrame.class);
    }
}
