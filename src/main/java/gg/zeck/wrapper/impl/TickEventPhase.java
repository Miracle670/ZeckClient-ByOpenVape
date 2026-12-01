package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MTickEventPhase;
import gg.zeck.wrapper.Wrapper;

public class TickEventPhase
extends Wrapper {
    public static TickEventPhase q() {
        return new TickEventPhase(MTickEventPhase.B(TickEventPhase.zeckInstance.getMappingsMapperCompat().R8));
    }

    public TickEventPhase(Object object) {
        super(object);
    }

    public static TickEventPhase J() {
        return new TickEventPhase(MTickEventPhase.G(TickEventPhase.zeckInstance.getMappingsMapperCompat().R8));
    }
}

