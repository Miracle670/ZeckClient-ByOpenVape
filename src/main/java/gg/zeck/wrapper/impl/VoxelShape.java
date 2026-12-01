package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class VoxelShape
extends Wrapper {
    public VoxelShape(Object handle) {
        super(handle);
    }

    public RenderItemFontBridge getBufferSource() {
        return new RenderItemFontBridge(VoxelShape.zeckInstance.getMappingsMapperCompat().Cl.getBufferSource(this.I));
    }
}
