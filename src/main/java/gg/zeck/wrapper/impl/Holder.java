package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MHolder;
import gg.zeck.wrapper.Wrapper;

import java.util.Optional;

public class Holder
extends Wrapper {
    public boolean F(ResourceKey jy_12) {
        return MHolder.q(Holder.zeckInstance.getMappingsMapperCompat().hN, this.I, jy_12.getObject());
    }

    public String Z() {
        return MHolder.F(Holder.zeckInstance.getMappingsMapperCompat().hN, this.I);
    }

    public static Holder A(Object object) {
        return new Holder(MHolder.f(Holder.zeckInstance.getMappingsMapperCompat().hN, object));
    }

    public Holder(Object object) {
        super(object);
    }

    public Object N() {
        return MHolder.E(Holder.zeckInstance.getMappingsMapperCompat().hN, this.I);
    }

    public Optional f() {
        return (Optional)MHolder.m(Holder.zeckInstance.getMappingsMapperCompat().hN, this.I);
    }
}

