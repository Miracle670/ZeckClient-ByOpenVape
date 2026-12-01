package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MModelRenderer;
import gg.zeck.wrapper.Wrapper;

public class ModelRenderer
extends Wrapper {
    public float j() {
        return MModelRenderer.h(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public float s() {
        return MModelRenderer.k(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public void n(boolean bl) {
        MModelRenderer.r(ModelRenderer.zeckInstance.getMappings().Rz, this.I, bl);
    }

    public ModelRenderer(Object object) {
        super(object);
    }

    public float M() {
        return MModelRenderer.i(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public float B() {
        return MModelRenderer.v(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public float q() {
        return MModelRenderer.b(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public float getRotateAngleY() {
        return MModelRenderer.s(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public float getRotateAngleZ() {
        return MModelRenderer.U(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public void S(boolean bl) {
        MModelRenderer.j(ModelRenderer.zeckInstance.getMappings().Rz, this.I, bl);
    }

    public float getRotateAngleX() {
        return MModelRenderer.c(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public int s$src$I$x0ut69() {
        return MModelRenderer.z(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public float F() {
        return MModelRenderer.t(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }

    public int C() {
        return MModelRenderer.j(ModelRenderer.zeckInstance.getMappings().Rz, this.I);
    }
}

