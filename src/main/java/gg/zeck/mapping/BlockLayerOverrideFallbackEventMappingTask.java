package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventBlockLayerOverrideFallback;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;

public class BlockLayerOverrideFallbackEventMappingTask
extends JavassistMappingTask {
    public BlockLayerOverrideFallbackEventMappingTask() {
        super(MappedClasses.lA);
    }

    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().N.gcMethod;
        EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(mappingMethod, EventBlockLayerOverrideFallback.class);
        eventInjectionSpec.setInsertBefore(true);
        this.registerEventInjection(eventInjectionSpec);
    }
}
