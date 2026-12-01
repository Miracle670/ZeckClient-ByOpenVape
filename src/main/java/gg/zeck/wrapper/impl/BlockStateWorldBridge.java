package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class BlockStateWorldBridge
extends Wrapper {
    public boolean isTag(Object tag) {
        return BlockStateWorldBridge.zeckInstance.getMappingsMapperCompat().hu.isTag(this.getObject(), tag);
    }

    public float getHeight(World world, BlockPos blockPosition) {
        return BlockStateWorldBridge.zeckInstance.getMappingsMapperCompat().hu.getHeight(this.getObject(), world.getObject(), blockPosition.getObject());
    }

    public BlockStateWorldBridge(Object handle) {
        super(handle);
    }

    public AbstractBlockState getType() {
        return new AbstractBlockState(BlockStateWorldBridge.zeckInstance.getMappingsMapperCompat().hu.getType(this.I));
    }

    public boolean isEmpty() {
        return BlockStateWorldBridge.zeckInstance.getMappingsMapperCompat().hu.isEmpty(this.I);
    }
}
