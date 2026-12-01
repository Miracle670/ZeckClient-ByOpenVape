package gg.zeck.module.render.hud;

import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.ui.click.frame.impl.hud.ArmorStatusHudFrame;
import gg.zeck.value.BooleanValue;

public class ArmorStatusHudModule
extends HudModule {
    public final BooleanValue compact = BooleanValue.create(this, "Compact", false);

    public ArmorStatusHudModule() {
        super("Armor Status", HudModuleGroup.HUD, "armor_status", ArmorStatusHudFrame.class);
        this.setSuffix("Shows your currently equipped armor, and its durability");
        this.addValue(this.compact);
    }
}
