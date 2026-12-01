package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MRegistrySimple;
import gg.zeck.wrapper.Wrapper;
import java.util.Set;

public class RegistrySimple
extends Wrapper {
    public Object S(Object object) {
        return MRegistrySimple.s(RegistrySimple.zeckInstance.getMappings().hD, this.I, object);
    }

    public Set D() {
        return RegistrySimple.zeckInstance.getMappings().hD.g(this.I);
    }

    public RegistrySimple(Object object) {
        super(object);
    }
}

