package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventBlockModelRender;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;

public class BlockModelRenderEventMappingTask
extends JavassistMappingTask {
    public BlockModelRenderEventMappingTask() {
        super(MappedClasses.VU);
    }

    @Override
    public void transform() {
        MappingMethod renderModelMethod = Zeck.INSTANCE.getMappings().hE.renderModelMethod;
        EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(renderModelMethod, EventBlockModelRender.class);
        eventInjectionSpec.setConstructorArguments("$0, $1, $2, $3, $4, $5, $6");
        eventInjectionSpec.setReturnExpression("$event.getResult()");
        this.registerEventInjection(eventInjectionSpec);
    }
}
