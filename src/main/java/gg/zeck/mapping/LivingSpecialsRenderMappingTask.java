package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventPreRenderLivingSpecials;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.wrapper.impl.ForgeVersion;

public class LivingSpecialsRenderMappingTask
extends JavassistMappingTask {
    public LivingSpecialsRenderMappingTask() {
        super(MappedClasses.uP);
    }


    @Override
    public void transform() {
        if (ForgeVersion.c() == ForgeVersion.MC_1_8_9.i()) {
            this.O(Zeck.INSTANCE.getMappings().U.V, EventPreRenderLivingSpecials.class, "$1", "");
            return;
        }
        if (ForgeVersion.c() != ForgeVersion.MC_1_21_11.i()) {
            return;
        }
        this.O(Zeck.INSTANCE.getMappings().U.d, EventPreRenderLivingSpecials.class, "$2", "0");
    }
}

