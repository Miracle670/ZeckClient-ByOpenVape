package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;
import java.util.List;

public class Ordering
extends Wrapper {
    public Ordering(Object wrappedObject) {
        super(wrappedObject);
    }

    public List sortedCopy(Iterable iterable) {
        return Ordering.zeckInstance.getMappingsMapperCompat().qm.sortedCopy(this.I, iterable);
    }
}
