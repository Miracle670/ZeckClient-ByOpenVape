package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MMatrixStackEntry;
import gg.zeck.wrapper.Wrapper;

public class MatrixStackEntry
extends Wrapper {
    public Matrix4f getMatrix() {
        return new Matrix4f(MMatrixStackEntry.getMatrix(MatrixStackEntry.zeckInstance.getMappingsMapperCompat().CK, this.I));
    }

    public MatrixStackEntry(Object wrappedObject) {
        super(wrappedObject);
    }
}
