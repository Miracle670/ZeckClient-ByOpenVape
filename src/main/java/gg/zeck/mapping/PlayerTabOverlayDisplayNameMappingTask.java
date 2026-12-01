package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventPlayerTabOverlayDisplayName;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;

public class PlayerTabOverlayDisplayNameMappingTask
extends JavassistMappingTask {
    @Override
    public void transform() {
        EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(Zeck.INSTANCE.getMappings().hP.O, EventPlayerTabOverlayDisplayName.class);
        eventInjectionSpec.setConstructorArguments("$0, $1");
        eventInjectionSpec.setReturnExpression("$event.getDisplayNameInstance()");
        this.registerEventInjection(eventInjectionSpec);
    }

    public PlayerTabOverlayDisplayNameMappingTask() {
        super(MappedClasses.lF);
    }
}
