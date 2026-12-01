package gg.zeck.module.render.hud;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventBlockRenderColorOverride;
import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.utils.MutableColor;
import gg.zeck.value.ColorValue;
import java.awt.Color;

public class BlockRenderColorOverrideHudModule
extends HudModule {
    private final ColorValue colorValue = ColorValue.create(this, "Color", new Color(255, 0, 0, 127));

    @EventHandler
    public void onBlockRenderColorOverride(EventBlockRenderColorOverride event) {
        MutableColor mutableColor = this.colorValue.getMutableColor();
        EventBlockRenderColorOverride.setColor((float)((Color)mutableColor).getRed() / 255.0f, (float)((Color)mutableColor).getGreen() / 255.0f, (float)((Color)mutableColor).getBlue() / 255.0f, (float)((Color)mutableColor).getAlpha() / 255.0f);
    }

    public BlockRenderColorOverrideHudModule() {
        super("Hit Color", HudModuleGroup.GAME, "hit_color_mod");
        this.setSuffix("Changes the color of damaged entities");
        this.addValue(this.colorValue);
    }
}

