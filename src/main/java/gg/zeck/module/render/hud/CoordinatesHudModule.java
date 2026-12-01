package gg.zeck.module.render.hud;

import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.ui.click.frame.impl.hud.CoordinatesHudFrame;
import gg.zeck.unmap.ModeOption;
import gg.zeck.value.ModeValue;

public class CoordinatesHudModule
extends HudModule {
    public final ModeOption verticalMode = new ModeOption("Vertical");
    public final ModeOption horizontalMode = new ModeOption("Horizontal");
    public final ModeValue displayMode = ModeValue.create((Object)this, "Display Type", this.horizontalMode, this.horizontalMode, this.verticalMode);

    public CoordinatesHudModule() {
        super("Coords", HudModuleGroup.HUD, "coords", CoordinatesHudFrame.class);
        this.setSuffix("Shows your current XYZ coordinates");
        this.addValue(this.displayMode);
    }
}
