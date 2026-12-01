package gg.zeck.value;

import gg.zeck.module.Mod;
import gg.zeck.module.SubModule;
import gg.zeck.unmap.ModeOption;

public class SubModuleValue<T extends SubModule>
extends ModeOption {
    private final T instance;

    public SubModuleValue(String name, T instance) {
        super(name);
        this.instance = instance;
    }

    public SubModuleValue(T instance) {
        this(((Mod)instance).getName(), instance);
    }

    public T getInstance() {
        return this.instance;
    }
}
