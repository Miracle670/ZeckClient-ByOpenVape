package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MTextureObject;
import gg.zeck.wrapper.Wrapper;

public class TextureObject
extends Wrapper {
    public void setFilter(boolean blur, boolean mipmap) {
        MTextureObject.setFilter(TextureObject.zeckInstance.getMappingsMapperCompat().textureObject, this.I, blur, mipmap);
    }

    public TextureObject(Object object) {
        super(object);
    }

    public int getId() {
        if (ForgeVersion.MC_1_21_6.d()) {
            TextureObjectHandle textureHandle = new TextureObjectHandle(MTextureObject.getTexture(TextureObject.zeckInstance.getMappingsMapperCompat().textureObject, this.I));
            return textureHandle.getId();
        }
        return MTextureObject.getGlTextureId(TextureObject.zeckInstance.getMappingsMapperCompat().textureObject, this.I);
    }
}
