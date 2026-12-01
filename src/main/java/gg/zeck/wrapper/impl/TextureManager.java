package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MTextureManager;
import gg.zeck.wrapper.Wrapper;

public class TextureManager
extends Wrapper {

    public TextureManager(Object object) {
        super(object);
    }

    public void bindTexture(ResourceLocation location) {
        if (ForgeVersion.MC_1_21_0.d()) {
            return;
        }
        MTextureManager.bindTexture(TextureManager.zeckInstance.getMappingsMapperCompat().textureManager, this.I, location.getObject());
    }

    public TextureObject getTexture(ResourceLocation location) {
        return new TextureObject(MTextureManager.getTexture(TextureManager.zeckInstance.getMappingsMapperCompat().textureManager, this.I, location.getObject()));
    }
}

