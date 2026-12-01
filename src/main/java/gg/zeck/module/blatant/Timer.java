package gg.zeck.module.blatant;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventPrePlayerTick;
import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.value.NumberValue;
import gg.zeck.wrapper.impl.Minecraft;

public class Timer
extends Mod {
    private static final long MODULE_ID = 853958073918623760L;
    private final NumberValue speedValue = NumberValue.create((Object)this, "Speed", "#.##", "", 0.1, 1.07, 2.0, 0.01);
    private boolean tickParity;

    @EventHandler
    public void onTick(EventPrePlayerTick eventPrePlayerTick) {
        this.tickParity = !this.tickParity;
        Minecraft.getTimer().setTimerSpeed(((Double)this.speedValue.getValue()).floatValue());
    }

    public Timer() {
        super("Timer", (int)MODULE_ID, Category.OTHER, "Modifies game timer");
        this.setDefaultVisibility(false);
        this.addValue(this.speedValue);
    }

    @Override
    public void onDisable() {
        Minecraft.getTimer().setTimerSpeed(1.0f);
    }

}

