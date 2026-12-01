package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventBlockLayerOverride;
import gg.zeck.event.impl.EventBlockRenderLayerGate;
import gg.zeck.event.impl.EventBlockShouldRender;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;

public class BlockRenderLayerEventMappingTask
extends JavassistMappingTask {
    public BlockRenderLayerEventMappingTask() {
        super(MappedClasses.Zk);
    }

    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().qg.J;
        EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(mappingMethod, EventBlockShouldRender.class);
        eventInjectionSpec.setConstructorArguments("$0");
        eventInjectionSpec.setReturnExpression("true");
        this.registerEventInjection(eventInjectionSpec);
        MappingMethod mappingMethod2 = Zeck.INSTANCE.getMappings().qg.S;
        EventInjectionSpec eventInjectionSpec2 = new EventInjectionSpec(mappingMethod2, EventBlockLayerOverride.class);
        eventInjectionSpec2.setConstructorArguments("$0");
        eventInjectionSpec2.setReturnExpression("($r) $event.getBlockLayer()");
        this.registerEventInjection(eventInjectionSpec2);
        MappingMethod mappingMethod3 = Zeck.INSTANCE.getMappings().qg.M;
        EventInjectionSpec eventInjectionSpec3 = new EventInjectionSpec(mappingMethod3, EventBlockRenderLayerGate.class);
        eventInjectionSpec3.setInsertBefore(true);
        eventInjectionSpec3.setReturnExpression("($r) 1");
        this.registerEventInjection(eventInjectionSpec3);
    }
}
