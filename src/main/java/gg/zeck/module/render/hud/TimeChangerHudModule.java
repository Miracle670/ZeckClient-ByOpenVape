package gg.zeck.module.render.hud;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventPreRenderTick;
import gg.zeck.event.impl.EventPreTick;
import gg.zeck.event.impl.EventWorldTime;
import gg.zeck.module.render.hud.HudModule;
import gg.zeck.module.render.hud.HudModuleGroup;
import gg.zeck.value.NumberValue;
import gg.zeck.wrapper.impl.ForgeVersion;
import gg.zeck.wrapper.impl.WorldClient;

public class TimeChangerHudModule
extends HudModule {
    private long overriddenWorldTime;
    private final NumberValue timeValue = NumberValue.create((Object)this, "Time", "#", "hours", 0.0, 12.0, 24.0, 1.0);

    private void applyWorldTime(WorldClient worldClient, long time) {
        if (ForgeVersion.MC_1_16_5.d()) {
            worldClient.getWorldInfo().setGameTime(time);
            worldClient.getWorldInfo().setDayTime(time);
        } else {
            worldClient.i(time);
        }
    }


    @EventHandler
    public void onPreRenderTick(EventPreRenderTick event) {
        if (ForgeVersion.MC_1_8_9.L()) {
            return;
        }
        if (event.getWorld().isNull()) {
            return;
        }
        double hours = (Double)this.timeValue.getValue();
        if ((hours -= 6.0) < 0.0) {
            hours = 24.0 + hours;
        }
        this.applyWorldTime(event.getWorld(), Math.round(hours * 1000.0));
    }

    public TimeChangerHudModule() {
        super("Time Changer", HudModuleGroup.GAME, "time_changer");
        this.setSuffix("Sets the in-game world time");
        this.addValue(this.timeValue);
    }

    @EventHandler
    public void onWorldTime(EventWorldTime event) {
        event.setWorldTime(this.overriddenWorldTime);
    }

    @EventHandler
    public void onTick(EventPreTick event) {
        if (ForgeVersion.MC_1_8_9.A()) {
            return;
        }
        double hours = (Double)this.timeValue.getValue();
        if ((hours -= 6.0) < 0.0) {
            hours = 24.0 + hours;
        }
        this.overriddenWorldTime = Math.round(hours * 1000.0);
    }
}

