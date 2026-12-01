package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ObjectToIntMapEntry
extends Wrapper {
    public int getIntValue() {
        return ObjectToIntMapEntry.zeckInstance.getMappings().objectToIntMapEntry.getIntValue(this.I);
    }

    public ObjectToIntMapEntry(Object wrappedObject) {
        super(wrappedObject);
    }

    public Object getKey() {
        return ObjectToIntMapEntry.zeckInstance.getMappings().objectToIntMapEntry.getKey(this.I);
    }
}
