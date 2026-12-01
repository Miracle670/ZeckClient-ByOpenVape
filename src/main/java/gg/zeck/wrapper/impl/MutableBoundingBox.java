package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class MutableBoundingBox
extends Wrapper {
    public static MutableBoundingBox create(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
        Object boundingBoxHandle = MutableBoundingBox.zeckInstance.getMappingsMapperCompat().mutableBoundingBox
                .create(minX, minY, minZ, maxX, maxY, maxZ);
        return new MutableBoundingBox(boundingBoxHandle);
    }

    public MutableBoundingBox(Object boundingBoxHandle) {
        super(boundingBoxHandle);
    }

    public boolean intersects(MutableBoundingBox other) {
        return MutableBoundingBox.zeckInstance.getMappingsMapperCompat().mutableBoundingBox
                .intersects(this.I, other.getObject());
    }
}
