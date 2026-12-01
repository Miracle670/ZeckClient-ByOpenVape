package gg.zeck.asm.transform.impl;

import gg.zeck.Zeck;
import gg.zeck.asm.helper.DescUtils;
import gg.zeck.asm.helper.TypedIndexedLocal;
import gg.zeck.asm.transform.ClassTransformer;
import gg.zeck.event.impl.EventGuiOpen;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;

public class GuiScreenOpenTransformer
extends ClassTransformer {
    public GuiScreenOpenTransformer() {
        super(MappedClasses.uH);
    }

    @Override
    public void transform() {
        MappingMethod setScreenMethod = Zeck.INSTANCE.getMappings().U.getGuiSetScreenMethod();
        if (setScreenMethod == null || setScreenMethod.getOwnerClass() != MappedClasses.uH) {
            throw new IllegalStateException("Gui.setScreen mapping is unavailable for the 26.2 GUI hook");
        }
        this.injectEventAtEntry(
                setScreenMethod,
                EventGuiOpen.class,
                new TypedIndexedLocal(1, DescUtils.getDescriptor(MappedClasses.VW))
                        .setDescriptorClass(Object.class));
    }
}
