package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MDirectionVector;
import gg.zeck.wrapper.Wrapper;

public class DirectionVector
extends Wrapper {
    public DirectionVector(Object wrappedObject) {
        super(wrappedObject);
    }

    public static DirectionVector positive() {
        return new DirectionVector(MDirectionVector.getPositive(DirectionVector.zeckInstance.getMappings().qx));
    }
}
