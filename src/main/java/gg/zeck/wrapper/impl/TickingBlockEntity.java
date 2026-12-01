package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MTickingBlockEntity;
import gg.zeck.wrapper.Wrapper;

public class TickingBlockEntity
extends Wrapper {
    public BlockPos getPos() {
        return new BlockPos(MTickingBlockEntity.getPos(TickingBlockEntity.zeckInstance.getMappingsMapperCompat().tickingBlockEntity, this.I));
    }

    public TickingBlockEntity(Object wrappedObject) {
        super(wrappedObject);
    }
}
