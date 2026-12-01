package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MModelPlayer;
import gg.zeck.wrapper.Wrapper;

public class ModelPlayer
extends Wrapper {
    public boolean isFlying() {
        return MModelPlayer.v(ModelPlayer.zeckInstance.getMappings().Ri, this.I);
    }

    public boolean N() {
        return MModelPlayer.u(ModelPlayer.zeckInstance.getMappings().Ri, this.I);
    }

    public float m$src$F$1kykyr0() {
        return MModelPlayer.p(ModelPlayer.zeckInstance.getMappings().Ri, this.I);
    }

    public boolean isCreativeMode() {
        return MModelPlayer.k(ModelPlayer.zeckInstance.getMappings().Ri, this.I);
    }

    public float l() {
        return MModelPlayer.Y(ModelPlayer.zeckInstance.getMappings().Ri, this.I);
    }

    public boolean H() {
        return MModelPlayer.D(ModelPlayer.zeckInstance.getMappings().Ri, this.I);
    }

    public void c(boolean bl) {
        MModelPlayer.t(ModelPlayer.zeckInstance.getMappings().Ri, this.I, bl);
    }

    public ModelPlayer(Object object) {
        super(object);
    }

    public boolean c() {
        return MModelPlayer.a(ModelPlayer.zeckInstance.getMappings().Ri, this.I);
    }

    public static ModelPlayer Q() {
        return new ModelPlayer(MModelPlayer.C(ModelPlayer.zeckInstance.getMappings().Ri));
    }

    public void G(float f) {
        MModelPlayer.H(ModelPlayer.zeckInstance.getMappings().Ri, this.I, f);
    }

    public void n(boolean bl) {
        MModelPlayer.y(ModelPlayer.zeckInstance.getMappings().Ri, this.I, bl);
    }

    public void R(float f) {
        MModelPlayer.E(ModelPlayer.zeckInstance.getMappings().Ri, this.I, f);
    }
}

