package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MBlockHorizontal;

public class BlockHorizontal
extends Block {
    public BlockHorizontal(Object wrappedObject) {
        super(wrappedObject);
    }

    public static BlockProperty facing() {
        return new BlockProperty(MBlockHorizontal.getFacing(BlockHorizontal.zeckInstance.getMappingsMapperCompat().a));
    }
}
