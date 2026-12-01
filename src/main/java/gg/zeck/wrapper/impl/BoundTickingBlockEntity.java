package gg.zeck.wrapper.impl;

public class BoundTickingBlockEntity
extends TickingBlockEntity {
    public BoundTickingBlockEntity(Object wrappedObject) {
        super(wrappedObject);
    }

    public Object getBlockEntity() {
        return BoundTickingBlockEntity.zeckInstance.getMappingsMapperCompat().boundTickingBlockEntity.getBlockEntity(this.I);
    }
}
