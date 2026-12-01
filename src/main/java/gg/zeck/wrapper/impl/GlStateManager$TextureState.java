package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class GlStateManager$TextureState
extends Wrapper {
    public GlStateManager$TextureState(Object textureStateHandle) {
        super(textureStateHandle);
    }

    public int getTextureName() {
        return GlStateManager$TextureState.zeckInstance.getMappingsMapperCompat().glTextureState.getTextureName(this.I);
    }

    public void setTextureName(int textureName) {
        GlStateManager$TextureState.zeckInstance.getMappingsMapperCompat().glTextureState
                .setTextureName(this.I, textureName);
    }
}
