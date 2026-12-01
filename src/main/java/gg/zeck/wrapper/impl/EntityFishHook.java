package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class EntityFishHook
extends Wrapper {
    public EntityFishHook(Object object) {
        super(object);
    }

    public boolean o() {
        return EntityFishHook.zeckInstance.getMappingsMapperCompat().Cr.isEmpty(this.I);
    }

    public AxisAlignedBB n() {
        return new AxisAlignedBB(EntityFishHook.zeckInstance.getMappingsMapperCompat().Cr.getBoundingBox(this.I));
    }
}

