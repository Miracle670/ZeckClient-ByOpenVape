package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingMethod;

public class MAbstractClientPlayer
extends Mapping {
    private final MappingMethod keyEventConstructor;

    public MAbstractClientPlayer() {
        super(MappedClasses.YM);
        this.keyEventConstructor = this.registerConstructor(new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
    }

    public Object createKeyEvent(int keyCode, int scanCode, int modifiers) {
        return this.keyEventConstructor.newInstance(keyCode, scanCode, modifiers);
    }
}

