package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.asm.helper.Local;
import gg.zeck.asm.transform.ClassTransformer;
import gg.zeck.event.impl.EventPostLocalPlayerTick;
import gg.zeck.event.impl.EventPreLocalPlayerTick;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class LocalPlayerTickClassTransformer
extends ClassTransformer {
    private void w() {
        if (ForgeVersion.MC_1_21_10.v()) {
            return;
        }
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().CC.z;
        this.injectEventAtEntry(mappingMethod, EventPreLocalPlayerTick.class, new Local("this").setDescriptorClass(Object.class));
        this.injectEventAtExit(mappingMethod, EventPostLocalPlayerTick.class, new Local("this").setDescriptorClass(Object.class));
    }

    public LocalPlayerTickClassTransformer() {
        super(MappedClasses.z5);
    }


    @Override
    public void transform() {
        this.w();
    }
}

