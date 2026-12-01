package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventPostRenderWorldPass;
import gg.zeck.event.impl.EventPreRenderWorldPass;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class RenderWorldPassEventMappingTask
extends JavassistMappingTask {
    public RenderWorldPassEventMappingTask() {
        super(ForgeVersion.MC_26_2.d() ? MappedClasses.LEVEL_EXTRACTOR : MappedClasses.zs);
    }

    @Override
    public void transform() {
        if (ForgeVersion.MC_1_21_4.d()) {
            try {
                MappingMethod mappingMethod = null;
                if (ForgeVersion.MC_1_21_10.d()) {
                    mappingMethod = Zeck.INSTANCE.getMappings().renderGlobal.extractVisibleEntitiesMethod;
                } else if (ForgeVersion.MC_1_21_4.d()) {
                    mappingMethod = Zeck.INSTANCE.getMappings().renderGlobal.renderEntitiesMethod;
                }
                this.c(mappingMethod, EventPreRenderWorldPass.class, "");
                this.k(mappingMethod, EventPostRenderWorldPass.class, "");
            }
            catch (Exception exception) {
                Zeck.logThrowable(exception);
            }
        }
    }
}
