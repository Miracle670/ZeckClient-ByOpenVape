package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

import java.util.List;

public class ShaderGroup
extends Wrapper {
    public ShaderGroup(Object object) {
        super(object);
    }

    public void resize(int n, int n2) {
        ShaderGroup.zeckInstance.getMappingsMapperCompat().Qv.G(this.I, n, n2);
    }

    public static ShaderGroup create(TextureManager textureManager, ShaderGroupState shaderGroupState, Framebuffer framebuffer, ResourceLocation resourceLocation) {
        return new ShaderGroup(ShaderGroup.zeckInstance.getMappingsMapperCompat().Qv.k(textureManager.getObject(), shaderGroupState.getObject(), framebuffer.getObject(), resourceLocation.getObject()));
    }

    public List getFramebuffers() {
        return ShaderGroup.zeckInstance.getMappingsMapperCompat().Qv.h(this.I);
    }
}

