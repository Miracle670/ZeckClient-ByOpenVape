package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MDefaultVertexFormats;
import gg.zeck.wrapper.Wrapper;

public class DefaultVertexFormats
extends Wrapper {
    public static DefaultVertexFormatBridge p() {
        return new DefaultVertexFormatBridge(MDefaultVertexFormats.getPositionColor(DefaultVertexFormats.zeckInstance.getMappingsMapperCompat().DC));
    }

    public DefaultVertexFormats(Object object) {
        super(object);
    }
}
