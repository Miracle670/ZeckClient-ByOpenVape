package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.mapping.EventPreRenderEntityForgeCallback;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;

public class LegacyEntityRenderPreEventMappingTask
extends JavassistMappingTask {
    private static final String c = "$0, $1, $3, $4, $5";

    public LegacyEntityRenderPreEventMappingTask() {
        super(MappedClasses.x);
    }

    @Override
    public void transform() {
        this.k(Zeck.INSTANCE.getMappings().legacyEntityRenderPreHook.constructorMethod, EventPreRenderEntityForgeCallback.class, c);
    }
}
