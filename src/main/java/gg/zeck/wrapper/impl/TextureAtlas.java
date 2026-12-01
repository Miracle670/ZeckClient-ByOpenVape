package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MTextureAtlasSpriteInfo;
import gg.zeck.wrapper.Wrapper;

public class TextureAtlas
extends Wrapper {
    public TextureAtlasSprite getSprite(ResourceLocation location) {
        return new TextureAtlasSprite(MTextureAtlasSpriteInfo.getSprite(TextureAtlas.zeckInstance.getMappings().textureAtlas, this.I, location.getObject()));
    }

    public TextureAtlas(Object object) {
        super(object);
    }

    public static ResourceLocation getBlocksAtlasLocation() {
        return new ResourceLocation(MTextureAtlasSpriteInfo.getBlocksAtlasLocation(TextureAtlas.zeckInstance.getMappings().textureAtlas));
    }

    public ResourceLocation getTextureLocation() {
        return new ResourceLocation(MTextureAtlasSpriteInfo.getTextureLocation(TextureAtlas.zeckInstance.getMappings().textureAtlas, this.I));
    }
}
