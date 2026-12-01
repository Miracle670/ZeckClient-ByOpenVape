package gg.zeck.asm.transform.impl;

import gg.zeck.Zeck;
import gg.zeck.asm.ITramsformNode;
import gg.zeck.asm.helper.DescUtils;
import gg.zeck.asm.helper.TypedIndexedLocal;
import gg.zeck.asm.transform.ClassTransformer;
import gg.zeck.event.impl.EventClickMouse;
import gg.zeck.event.impl.EventGuiOpen;
import gg.zeck.event.impl.EventRightClickMouse;
import gg.zeck.event.impl.EventSendClickBlockToController;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.wrapper.impl.ForgeVersion;

public class MinecraftMouseActionTransformer
extends ClassTransformer {
    public MinecraftMouseActionTransformer() {
        super(MappedClasses.uP);
    }

    @Override
    public void transform() {
        if (ForgeVersion.MC_1_20_6.v() && !ForgeVersion.MC_1_20_1.d()) {
            this.injectEventAtEntry(Zeck.INSTANCE.getMappings().U.q, EventClickMouse.class, new ITramsformNode[0]);
        }
        if (ForgeVersion.MC_26_2.v()) {
            this.injectEventAtEntry(
                    Zeck.INSTANCE.getMappings().U.OS,
                    EventGuiOpen.class,
                    new TypedIndexedLocal(1, DescUtils.getDescriptor(MappedClasses.VW))
                            .setDescriptorClass(Object.class));
        }
        if (ForgeVersion.MC_1_20_1.d()) {
            // 1.20.1 Minecraft.startAttack() returns boolean and has no
            // parameters; the event dispatch (which returns on cancel) would
            // emit an IRETURN on an empty stack. Skip the click event here.
            return;
        }
        this.injectEventAtEntry(Zeck.INSTANCE.getMappings().U.g, EventRightClickMouse.class, new ITramsformNode[0]);
        this.injectEventAtEntry(Zeck.INSTANCE.getMappings().U.Of, EventSendClickBlockToController.class, new ITramsformNode[0]);
    }

}

