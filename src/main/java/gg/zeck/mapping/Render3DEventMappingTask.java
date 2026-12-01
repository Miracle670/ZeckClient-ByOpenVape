package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.mapping.EventRender3DCallback;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class Render3DEventMappingTask
extends JavassistMappingTask {
    private static final String c = "$1";

    public Render3DEventMappingTask() {
        super(MappedClasses.zs);
    }

    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().renderGlobal.renderLevelMethod;
        this.k(mappingMethod, EventRender3DCallback.class,
                (ForgeVersion.MC_26_1.d() || ForgeVersion.MC_1_21_10.d()) ? "$5" : c);
    }
}
