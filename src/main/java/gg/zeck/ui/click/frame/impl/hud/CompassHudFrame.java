package gg.zeck.ui.click.frame.impl.hud;

import gg.zeck.module.render.hud.CompassHudModule;
import gg.zeck.ui.click.frame.impl.hud.CompassStripComponent;
import gg.zeck.ui.click.frame.impl.hud.HudModuleConfigFrameBase;

public class CompassHudFrame
extends HudModuleConfigFrameBase {
    private static final String FRAME_NAME = "CompassFrame";

    @Override
    public void renderHudContent() {
    }

    public CompassHudFrame() {
        super(CompassHudModule.class);
        this.h(new CompassStripComponent(this), new Object[0]);
    }

    @Override
    public double L() {
        return 30.0;
    }

    @Override
    public double A() {
        return 308.0;
    }

    @Override
    public String getName() {
        return FRAME_NAME;
    }
}
