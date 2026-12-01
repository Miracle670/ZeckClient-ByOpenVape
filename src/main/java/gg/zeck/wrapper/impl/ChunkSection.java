package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ChunkSection
extends Wrapper {
    public char[] C() {
        return ChunkSection.zeckInstance.getMappingsMapperCompat().Rx.L(this.I);
    }

    public int l() {
        return ChunkSection.zeckInstance.getMappingsMapperCompat().Rx.r(this.I);
    }

    public static Object u(int n, boolean bl) {
        if (ForgeVersion.MC_1_16_5.d()) {
            return ChunkSection.zeckInstance.getMappingsMapperCompat().Rx.i(n);
        }
        return ChunkSection.zeckInstance.getMappingsMapperCompat().Rx.U(n, bl);
    }

    public void g(int n, int n2, int n3, BlockState pa_22) {
        if (ForgeVersion.MC_1_16_5.d()) {
            ChunkSection.zeckInstance.getMappingsMapperCompat().Rx.J(this.I, n, n2, n3, pa_22.getObject(), false);
        } else {
            ChunkSection.zeckInstance.getMappingsMapperCompat().Rx.K(this.I, n, n2, n3, pa_22.getObject());
        }
    }

    public ChunkSection(Object object) {
        super(object);
    }

}

