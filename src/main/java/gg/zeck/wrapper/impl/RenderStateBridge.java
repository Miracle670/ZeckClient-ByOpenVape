package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MRenderStateBridge;
import gg.zeck.wrapper.Wrapper;

public class RenderStateBridge
extends Wrapper {
    public double k() {
        return MRenderStateBridge.Z(RenderStateBridge.zeckInstance.getMappingsMapperCompat().q3, this.I);
    }

    public ITextComponent d() {
        return new ITextComponent(RenderStateBridge.zeckInstance.getMappingsMapperCompat().q3.u(this.I));
    }

    public double L() {
        return MRenderStateBridge.g(RenderStateBridge.zeckInstance.getMappingsMapperCompat().q3, this.I);
    }

    public RenderStateBridge(Object object) {
        super(object);
    }

    public double F() {
        return MRenderStateBridge.Y(RenderStateBridge.zeckInstance.getMappingsMapperCompat().q3, this.I);
    }

    public void Z(ITextComponent t3_02) {
        RenderStateBridge.zeckInstance.getMappingsMapperCompat().q3.q(this.I, t3_02.getObject());
    }
}

