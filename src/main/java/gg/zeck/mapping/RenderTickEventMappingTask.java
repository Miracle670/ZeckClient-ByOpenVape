package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.asm.ITramsformNode;
import gg.zeck.asm.helper.DescUtils;
import gg.zeck.asm.helper.TypedIndexedLocal;
import gg.zeck.asm.transform.ClassTransformer;
import gg.zeck.event.impl.EventPostRenderTick;
import gg.zeck.event.impl.EventPreRenderTick;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class RenderTickEventMappingTask
extends ClassTransformer {

    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().RY.J;
        if (ForgeVersion.MC_1_21_4.d()) {
            this.injectEventAtEntry(mappingMethod, EventPreRenderTick.class, new TypedIndexedLocal(1, DescUtils.getDescriptor(MappedClasses.uy)).setDescriptorClass(Object.class));
            if (!ForgeVersion.MC_26_2.d()) {
                // 26.2 draws the ClickGUI at the GuiRenderer.render injection
                // point (EventRender2D.create, once per frame); the
                // GameRenderer.update exit is before the frame composite, so
                // anything drawn there would be overwritten anyway.
                this.injectEventAtExit(mappingMethod, EventPostRenderTick.class, new ITramsformNode[0]);
            }
        }
    }

    public RenderTickEventMappingTask() {
        super(MappedClasses.FW);
    }
}

