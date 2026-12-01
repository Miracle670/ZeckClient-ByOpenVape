package gg.zeck.wrapper.impl;

public class RegistryNamespaced
extends RegistrySimple {
    public Object getByValue(int id) {
        return RegistryNamespaced.zeckInstance.getMappingsMapperCompat().qc.getByValue(this.I, id);
    }

    public RegistryNamespaced(Object wrappedObject) {
        super(wrappedObject);
    }
}
