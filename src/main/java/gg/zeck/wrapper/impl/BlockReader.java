package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class BlockReader
extends Wrapper {
    public BlockReader(Object object) {
        super(object);
    }

    public BlockStatePredicate f(BlockPos blockPos) {
        return new BlockStatePredicate(BlockReader.zeckInstance.getMappingsMapperCompat().y.getBlockState(this.I, blockPos.getObject()));
    }
}
