package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventEntityRendererRayTrace;
import gg.zeck.event.impl.EventPostEntityUpdate;
import gg.zeck.event.impl.EventPostLivingTravel;
import gg.zeck.event.impl.EventPotionEffectCheck;
import gg.zeck.event.impl.EventPreEntityUpdate;
import gg.zeck.event.impl.EventPreLivingTravel;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class EntityLivingBaseEventMappingTask
extends JavassistMappingTask {
    public EntityLivingBaseEventMappingTask() {
        super(MappedClasses.zm);
    }


    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().Rr.V;
        this.c(mappingMethod, EventPreEntityUpdate.class, "$0");
        this.k(mappingMethod, EventPostEntityUpdate.class, "$0");
        MappingMethod mappingMethod2 = Zeck.INSTANCE.getMappings().hx.U;
        this.c(mappingMethod2, EventPreLivingTravel.class, "$0");
        this.k(mappingMethod2, EventPostLivingTravel.class, "$0");
        if (ForgeVersion.MC_1_8_9.L()) {
            EventInjectionSpec eventInjectionSpec;
            if (!Zeck.INSTANCE.isLabyModPresent()) {
                eventInjectionSpec = new EventInjectionSpec(Zeck.INSTANCE.getMappings().Rr.jL, EventEntityRendererRayTrace.class);
                eventInjectionSpec.setConstructorArguments("$0, $1");
                eventInjectionSpec.setReturnExpression("($r) $event.getVec();");
                this.registerEventInjection(eventInjectionSpec);
            }
            eventInjectionSpec = new EventInjectionSpec(Zeck.INSTANCE.getMappings().hx.s, EventPotionEffectCheck.class);
            eventInjectionSpec.setConstructorArguments("$0, $1");
            eventInjectionSpec.setReturnExpression("($r) $event.isActive();");
            this.registerEventInjection(eventInjectionSpec);
        }
    }
}

