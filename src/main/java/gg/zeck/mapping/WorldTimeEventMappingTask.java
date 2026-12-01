package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventWorldTime;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;

public class WorldTimeEventMappingTask
extends JavassistMappingTask {
    @Override
    public void transform() {
        EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(Zeck.INSTANCE.getMappings().worldInfo.getWorldTimeMethod, EventWorldTime.class);
        eventInjectionSpec.setConstructorArguments("$0");
        eventInjectionSpec.setReturnExpression("$event.getWorldTime()");
        this.registerEventInjection(eventInjectionSpec);
    }

    public WorldTimeEventMappingTask() {
        super(MappedClasses.WORLD_INFO);
    }
}
