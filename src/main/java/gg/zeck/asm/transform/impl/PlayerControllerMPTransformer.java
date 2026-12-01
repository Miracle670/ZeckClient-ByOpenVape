package gg.zeck.asm.transform.impl;

import gg.zeck.Zeck;
import gg.zeck.asm.helper.IndexedLocal;
import gg.zeck.asm.transform.ClassTransformer;
import gg.zeck.event.impl.EventPostAttack;
import gg.zeck.event.impl.EventPreAttack;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.PlayerControllerMPEventMappingTask;

public class PlayerControllerMPTransformer
extends ClassTransformer {
    private static int opaqueState;

    static {
        if (PlayerControllerMPTransformer.opaquePredicate() != 0) {
            PlayerControllerMPTransformer.setOpaqueState(19);
        }
    }

    public static int getOpaqueState() {
        return opaqueState;
    }

    public PlayerControllerMPTransformer() {
        super(MappedClasses.ld);
    }


    public static void setOpaqueState(int state) {
        opaqueState = state;
    }

    @Override
    public void transform() {
        if (!PlayerControllerMPEventMappingTask.U) {
            return;
        }
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().hj.i;
        this.injectEventAtEntry(mappingMethod, EventPreAttack.class, new IndexedLocal(2).setDescriptorClass(Object.class));
        this.injectEventAtExit(mappingMethod, EventPostAttack.class, new IndexedLocal(2).setDescriptorClass(Object.class));
    }

    public static int opaquePredicate() {
        int state = PlayerControllerMPTransformer.getOpaqueState();
        if (state == 0) {
            return 52;
        }
        return 0;
    }
}

