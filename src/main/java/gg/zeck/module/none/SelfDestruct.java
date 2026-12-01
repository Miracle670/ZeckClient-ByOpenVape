package gg.zeck.module.none;

import gg.zeck.event.EventHandler;
import gg.zeck.event.impl.EventPreTick;
import gg.zeck.module.Category;
import gg.zeck.module.Mod;

public class SelfDestruct
extends Mod {
    @EventHandler
    public void onTick(EventPreTick eventPreTick) {
    }

    public SelfDestruct() {
        super("SelfDestruct", 1, Category.NONE, "You can press LEFT CONTROL + HOME on your keyboard to self destruct at any time, including while in a portal, GUI, or menu");
    }

    @Override
    public void onEnable() {
    }
}
