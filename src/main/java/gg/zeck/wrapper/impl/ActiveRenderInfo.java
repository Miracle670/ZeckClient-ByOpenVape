package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MActiveRenderInfo;
import gg.zeck.wrapper.Wrapper;

public class ActiveRenderInfo
extends Wrapper {
    public Entity W() {
        return new Entity(MActiveRenderInfo.Z(ActiveRenderInfo.zeckInstance.getMappings().hi, this.I));
    }

    public void g(Vec3 vec3) {
        MActiveRenderInfo.P(ActiveRenderInfo.zeckInstance.getMappings().hi, this.I, vec3.getObject());
    }

    public Quaternion G() {
        return new Quaternion(MActiveRenderInfo.d(ActiveRenderInfo.zeckInstance.getMappings().hi, this.I));
    }

    public float Z() {
        return MActiveRenderInfo.q(ActiveRenderInfo.zeckInstance.getMappings().hi, this.I);
    }

    public float x() {
        return MActiveRenderInfo.A(ActiveRenderInfo.zeckInstance.getMappings().hi, this.I);
    }

    public Vec3 o() {
        return new Vec3(MActiveRenderInfo.p(ActiveRenderInfo.zeckInstance.getMappings().hi, this.I));
    }

    public ActiveRenderInfo(Object object) {
        super(object);
    }

    public BlockReader x$src$Lgg_zeck_wrapper_impl_BlockReader_$120g8sh() {
        return new BlockReader(MActiveRenderInfo.i(ActiveRenderInfo.zeckInstance.getMappings().hi, this.I));
    }
}

