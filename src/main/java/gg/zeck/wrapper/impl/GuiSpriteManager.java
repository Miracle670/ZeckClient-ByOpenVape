package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class GuiSpriteManager
extends Wrapper {
    public TextureAtlasSprite getSprite(ResourceLocation resourceLocation) {
        return new TextureAtlasSprite(GuiSpriteManager.zeckInstance.getMappingsMapperCompat().h4.getSprite(this.I, resourceLocation.getObject()));
    }

    public GuiSpriteManager(Object handle) {
        super(handle);
    }
}
