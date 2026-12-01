package gg.zeck.module.render.hud;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventPrePlayerTick;
import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.wrapper.impl.EntityPlayerSP;
import gg.zeck.wrapper.impl.Minecraft;

public class NoHurtDelayHudModule
extends HudModule {
    public NoHurtDelayHudModule() {
        super("NoJumpDelay", HudModuleGroup.GAME, "no_jump_delay");
        this.setSuffix("Removes the delay between jumps when hitting a block above you");
    }

    @EventHandler
    public void onTick(EventPrePlayerTick event) {
        EntityPlayerSP player = Minecraft.thePlayer();
        player.L(0);
    }
}
