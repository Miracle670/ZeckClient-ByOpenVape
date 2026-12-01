package gg.zeck.wrapper.impl;

public class ItemCameraTransformLeaf
extends ItemCameraTransformIntermediate {
    public ItemCameraTransformSubtypeValue getKey() {
        return new ItemCameraTransformSubtypeValue(ItemCameraTransformLeaf.zeckInstance.getMappingsMapperCompat().C.getKey(this.I));
    }

    public ItemCameraTransformLeaf(Object wrappedObject) {
        super(wrappedObject);
    }
}
