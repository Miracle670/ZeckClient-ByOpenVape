package gg.zeck.module.render.freecam;

import gg.zeck.Zeck;
import gg.zeck.event.EventListener;
import gg.zeck.module.Mod;

public abstract class FreecamController<T extends Mod>
implements EventListener {
    protected static final Zeck ZECK = Zeck.INSTANCE;
    protected final T module;

    public FreecamController(T module) {
        this.module = module;
    }

    public T getModule() {
        return this.module;
    }

    public void onEnable() {
    }

    public void onDisable() {
    }
}

