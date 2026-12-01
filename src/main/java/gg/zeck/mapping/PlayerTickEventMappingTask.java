package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventPostPlayerTick;
import gg.zeck.event.impl.EventPrePlayerTick;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.PlayerNameFormatCallback;
import gg.zeck.wrapper.impl.ForgeVersion;

public class PlayerTickEventMappingTask
extends JavassistMappingTask {
    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().Rr.V;
        this.c(mappingMethod, EventPrePlayerTick.class, "$0");
        this.k(mappingMethod, EventPostPlayerTick.class, "$0");
        if (ForgeVersion.MC_1_21_10.v()) {
            MappingMethod mappingMethod2 = Zeck.INSTANCE.getMappings().Rr.jO;
            EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(mappingMethod2, PlayerNameFormatCallback.class);
            eventInjectionSpec.setConstructorArguments("$0");
            eventInjectionSpec.setReturnExpression("($r) $event.getRawDisplayName()");
            this.registerEventInjection(eventInjectionSpec);
        }
    }

    public PlayerTickEventMappingTask() {
        super(MappedClasses.Yl);
    }
}
