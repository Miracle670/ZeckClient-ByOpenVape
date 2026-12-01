package gg.zeck.module.blatant;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventPrePlayerTick;
import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.value.NumberValue;
import gg.zeck.value.RandomValue;

public class OmniSprint
extends Mod {
    private final RandomValue rate = RandomValue.create(this, "Rate", "#.#", "", 0.0, 1.0, 3.0, 10.0);
    private final NumberValue rateChange = NumberValue.create(this, "Rate Change", "#.#", "", 0.0, 1.0, 5.0);
    private float currentRate;
    private long lastUpdateTime;

    @EventHandler
    public void onTick(EventPrePlayerTick eventPrePlayerTick) {
    }

    public OmniSprint() {
        super("OmniSprint", -256, Category.OTHER);
        this.addValue(this.rate, this.rateChange);
    }
}

