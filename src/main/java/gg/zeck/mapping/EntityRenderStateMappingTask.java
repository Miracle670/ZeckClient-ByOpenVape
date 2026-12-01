package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventEntityRenderState;
import gg.zeck.mapping.EventPreRenderEntityCallback;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class EntityRenderStateMappingTask
extends JavassistMappingTask {

    @Override
    public void transform() {
        if (!ForgeVersion.MC_1_7_10.L()) {
            MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().qe.p;
            if (ForgeVersion.MC_1_21_10.d()) {
                MappingMethod mappingMethod2 = Zeck.INSTANCE.getMappings().qe.z;
                this.k(mappingMethod2, EventEntityRenderState.class, "$1, $2");
                return;
            }
            if (ForgeVersion.MC_1_21_0.d()) {
                return;
            }
            if (ForgeVersion.MC_1_16_5.d()) {
                this.c(mappingMethod, EventPreRenderEntityCallback.class, "$1, $4");
                return;
            }
            if (!mappingMethod.hasResolutionFailed()) {
                this.c(mappingMethod, EventPreRenderEntityCallback.class, "$1, $2, $3, $4");
            }
        }
    }

    public EntityRenderStateMappingTask() {
        super(MappedClasses.VQ);
    }
}

