package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class AtomicReferenceArrayBridge
extends Wrapper {
    public AtomicReferenceArray getChunks() {
        return (AtomicReferenceArray)AtomicReferenceArrayBridge.zeckInstance.getMappingsMapperCompat().H.getChunks(this.I);
    }

    public AtomicReferenceArrayBridge(Object wrappedObject) {
        super(wrappedObject);
    }
}
