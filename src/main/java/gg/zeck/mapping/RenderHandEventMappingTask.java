package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventPostRenderHand;
import gg.zeck.event.impl.EventPreRenderHand;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;

public class RenderHandEventMappingTask
extends JavassistMappingTask {
    @Override
    public void transform() {
        if (Zeck.INSTANCE.getMappings().RY.x != null && !Zeck.INSTANCE.getMappings().RY.x.hasResolutionFailed()) {
            this.c(Zeck.INSTANCE.getMappings().RY.x, EventPreRenderHand.class, "");
            this.k(Zeck.INSTANCE.getMappings().RY.x, EventPostRenderHand.class, "");
        }
    }

    public RenderHandEventMappingTask() {
        super(MappedClasses.lt);
    }

}

