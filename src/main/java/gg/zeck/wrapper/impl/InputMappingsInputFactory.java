package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class InputMappingsInputFactory
extends Wrapper {
    public static InputMappingsInputFactory create(int keyCode, int scanCode, int modifiers) {
        return new InputMappingsInputFactory(InputMappingsInputFactory.zeckInstance.getMappingsMapperCompat().Du.createKeyEvent(keyCode, scanCode, modifiers));
    }

    public InputMappingsInputFactory(Object handle) {
        super(handle);
    }
}
