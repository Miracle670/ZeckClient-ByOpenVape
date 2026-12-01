package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MInputMappings;
import gg.zeck.wrapper.Wrapper;

public class InputMappings
extends Wrapper {
    public static InputMappings S(int n, int n2) {
        return new InputMappings(MInputMappings.k(InputMappings.zeckInstance.getMappingsMapperCompat().CW, n, n2));
    }

    public InputMappings(Object object) {
        super(object);
    }
}

