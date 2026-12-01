package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MKeyboardHandler;
import gg.zeck.wrapper.Wrapper;

public class KeyboardHandler
extends Wrapper {
    public KeyboardHandler(Object object) {
        super(object);
    }

    public String F() {
        return MKeyboardHandler.X(KeyboardHandler.zeckInstance.getMappingsMapperCompat().CR, this.I);
    }

    public void y(String string) {
        MKeyboardHandler.f(KeyboardHandler.zeckInstance.getMappingsMapperCompat().CR, this.I, string);
    }
}

