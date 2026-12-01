package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventPreRenderPlayerSpec;
import gg.zeck.event.impl.EventRenderPlayerPost;
import gg.zeck.event.impl.EventRenderPlayerPre;
import gg.zeck.event.impl.EventSetArmorModel;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class RenderPlayerEventMappingTask
extends JavassistMappingTask {
    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().renderPlayer.renderMethod;
        if (!ForgeVersion.MC_1_21_0.d()) {
            if (ForgeVersion.MC_1_16_5.d()) {
                this.c(mappingMethod, EventRenderPlayerPre.class, "$0, $1, $3, $4");
                this.k(mappingMethod, EventRenderPlayerPost.class, "$0, $1, $3, $4");
            } else {
                this.c(mappingMethod, EventRenderPlayerPre.class, "$0, $1, $2, $3, $4, $6");
                this.k(mappingMethod, EventRenderPlayerPost.class, "$0, $1, $6");
                if (ForgeVersion.MC_1_7_10.L()) {
                    MappingMethod mappingMethod2 = Zeck.INSTANCE.getMappings().renderPlayer.shouldRenderPassMethod;
                    EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(mappingMethod2, EventSetArmorModel.class);
                    eventInjectionSpec.setConstructorArguments("$1, $2, $3");
                    eventInjectionSpec.setReturnExpression("($r) $event.getResult()");
                    this.registerEventInjection(eventInjectionSpec);
                    MappingMethod mappingMethod3 = Zeck.INSTANCE.getMappings().renderPlayer.renderEquippedItemsMethod;
                    this.c(mappingMethod3, EventPreRenderPlayerSpec.class, "$1, $2");
                }
            }
        }
    }

    public RenderPlayerEventMappingTask() {
        super(MappedClasses.D0);
    }

}

