package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.ItemStackTooltipCallback;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class ItemStackTooltipMappingTask
extends JavassistMappingTask {

    public ItemStackTooltipMappingTask() {
        super(MappedClasses.VK);
    }

    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().q8.J;
        EventInjectionSpec eventInjectionSpec = new EventInjectionSpec(mappingMethod, ItemStackTooltipCallback.class);
        eventInjectionSpec.setConstructorArguments("$0, $1, $2");
        eventInjectionSpec.setReturnExpression("($r) $event.getTooltip()");
        if (ForgeVersion.MC_1_17.v()) {
            this.registerEventInjection(eventInjectionSpec);
            try {
                this.F(mappingMethod).getMethodInfo().rebuildStackMap(e);
            }
            catch (Exception exception) {
                throw new IllegalStateException("Could not rebuild ItemStack tooltip stack map", exception);
            }
        }
    }
}

