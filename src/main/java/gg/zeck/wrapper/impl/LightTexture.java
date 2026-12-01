package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MLightTexture;
import gg.zeck.wrapper.Wrapper;

public class LightTexture
extends Wrapper {
    public void Z(float f) {
        MLightTexture.B(LightTexture.zeckInstance.getMappingsMapperCompat().hF, this.I, f);
    }

    public void V() {
        if (ForgeVersion.MC_1_21_11.d()) {
            return;
        }
        MLightTexture.f(LightTexture.zeckInstance.getMappingsMapperCompat().hF, this.I);
    }

    public LightTexture(Object object) {
        super(object);
    }


    public void X() {
        if (ForgeVersion.MC_1_21_11.d()) {
            return;
        }
        MLightTexture.z(LightTexture.zeckInstance.getMappingsMapperCompat().hF, this.I);
    }
}

