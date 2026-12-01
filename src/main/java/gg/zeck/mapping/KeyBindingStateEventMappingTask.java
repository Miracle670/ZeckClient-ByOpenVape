package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventKeyBindingState;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.wrapper.impl.ForgeVersion;

public class KeyBindingStateEventMappingTask
extends JavassistMappingTask {
    private static final String c;

    public KeyBindingStateEventMappingTask() {
        super(MappedClasses.DR);
    }

    @Override
    public void transform() {
        if (ForgeVersion.MC_1_16_5.d()) {
            this.O(Zeck.INSTANCE.getMappings().hJ.s, EventKeyBindingState.class, c, "");
            return;
        }
    }


    static {
        try {
            c = "$0, $1";
        }
        catch (Exception exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }
}

