package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MRenderItemContext;
import gg.zeck.wrapper.Wrapper;

public class RenderItemContext
extends Wrapper {
    public static RenderItemContext gui() {
        return new RenderItemContext(MRenderItemContext.getGui(RenderItemContext.zeckInstance.getMappingsMapperCompat().A));
    }

    public RenderItemContext(Object wrappedObject) {
        super(wrappedObject);
    }
}
