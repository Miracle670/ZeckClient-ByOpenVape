package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventPreRenderEntity;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class RenderManagerEntityMappingTask
extends JavassistMappingTask {
    @Override
    public void transform() {
        MappingMethod mappingMethod;
        if (ForgeVersion.MC_1_8_9.L() && !(mappingMethod = Zeck.INSTANCE.getMappings().CA.W).hasResolutionFailed()) {
            this.O(mappingMethod, EventPreRenderEntity.class, "$1", "false");
        }
        if (ForgeVersion.MC_1_16_5.d() && !(mappingMethod = Zeck.INSTANCE.getMappings().CA.W).hasResolutionFailed()) {
            this.c(mappingMethod, EventPreRenderEntity.class, "$1");
        }
    }


    public RenderManagerEntityMappingTask() {
        super(MappedClasses.Dc);
    }
}

