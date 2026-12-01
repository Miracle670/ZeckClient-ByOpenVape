package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class RenderStateBuilder
extends Wrapper {
    public RenderStateBuilder(Object builderHandle) {
        super(builderHandle);
    }

    public static void drawWithShader(RenderState renderState) {
        RenderStateBuilder.zeckInstance.getMappingsMapperCompat().renderStateBuilder
                .drawWithShader(renderState.getObject());
    }
}
