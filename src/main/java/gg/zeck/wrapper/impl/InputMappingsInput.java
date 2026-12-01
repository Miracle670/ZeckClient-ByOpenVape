package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MInputMappingsInput;
import gg.zeck.wrapper.Wrapper;

public class InputMappingsInput
extends Wrapper {
    public InputMappingsInput(Object wrappedObject) {
        super(wrappedObject);
    }

    public int getKeyCode() {
        return MInputMappingsInput.getKeyCode(InputMappingsInput.zeckInstance.getMappingsMapperCompat().hm, this.I);
    }
}
