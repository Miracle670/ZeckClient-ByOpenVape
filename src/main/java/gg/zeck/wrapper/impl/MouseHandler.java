package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MInputMappings;
import gg.zeck.wrapper.Wrapper;

public class MouseHandler
extends Wrapper {
    public void O() {
        MInputMappings.F$src$V$13evi63(MouseHandler.zeckInstance.getMappings().CW, this.I);
    }

    public double R() {
        return MInputMappings.g(MouseHandler.zeckInstance.getMappings().CW, this.I);
    }

    public MouseHandler(Object object) {
        super(object);
    }

    public void L(long l, int n, boolean bl) {
        MInputMappings.d(MouseHandler.zeckInstance.getMappings().CW, this.I, l, n, bl);
    }

    public void u() {
        MInputMappings.V(MouseHandler.zeckInstance.getMappings().CW, this.I);
    }

    public int d() {
        return MInputMappings.T(MouseHandler.zeckInstance.getMappings().CW, this.I);
    }

    public int z() {
        return MInputMappings.F(MouseHandler.zeckInstance.getMappings().CW, this.I);
    }

    public boolean Z() {
        return MInputMappings.w(MouseHandler.zeckInstance.getMappings().CW, this.I);
    }

    public double b() {
        return MInputMappings.B(MouseHandler.zeckInstance.getMappings().CW, this.I);
    }
}

