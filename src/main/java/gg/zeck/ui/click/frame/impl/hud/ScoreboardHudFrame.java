package gg.zeck.ui.click.frame.impl.hud;

import gg.zeck.module.render.hud.ScoreboardHudModule;
import gg.zeck.ui.click.frame.impl.hud.HudModuleConfigFrameBase;
import gg.zeck.utils.Vec3d;

public class ScoreboardHudFrame
extends HudModuleConfigFrameBase {
    private final ScoreboardHudModule scoreboardModule = (ScoreboardHudModule)this.getModule();
    private static final String FRAME_NAME = "Scoreboard";

    @Override
    public String getName() {
        return FRAME_NAME;
    }

    public ScoreboardHudFrame() {
        super(ScoreboardHudModule.class);
    }

    @Override
    public void renderHudContent() {
        Vec3d vec3d = this.scoreboardModule.renderScoreboard(
                this.G$src$D$1b2f02a(), this.n(), this.shouldDrawBackground());
        this.o(vec3d.getX() + 2.0);
        this.Y(vec3d.getY());
    }

    @Override
    public boolean shouldRenderHudBackground() {
        return false;
    }
}
