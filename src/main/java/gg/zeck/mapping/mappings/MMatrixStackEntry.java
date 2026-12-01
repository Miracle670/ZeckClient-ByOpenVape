package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;

public class MMatrixStackEntry
extends Mapping {
    private static final String MATRIX_FIELD_NAME = "matrix";
    private final MappingField matrixField;

    private Object readMatrix(Object matrixStackEntry) {
        return this.matrixField.getObject(matrixStackEntry);
    }

    public static Object getMatrix(MMatrixStackEntry mapping, Object matrixStackEntry) {
        return mapping.readMatrix(matrixStackEntry);
    }

    public MMatrixStackEntry() {
        super(MappedClasses.G);
        this.matrixField = this.J(MATRIX_FIELD_NAME, true, MappedClasses.qr);
    }
}

