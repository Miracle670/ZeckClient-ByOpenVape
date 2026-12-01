package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class TextureObjectHandle
extends Wrapper {
    public int resolveFramebufferId(int depthTextureId) {
        return TextureObjectHandle.zeckInstance.getMappingsMapperCompat().gpuTexture.resolveFramebufferId(this.I, depthTextureId);
    }

    public int getId() {
        return TextureObjectHandle.zeckInstance.getMappingsMapperCompat().gpuTexture.getTextureId(this.I);
    }

    public TextureObjectHandle(Object object) {
        super(object);
    }
}
