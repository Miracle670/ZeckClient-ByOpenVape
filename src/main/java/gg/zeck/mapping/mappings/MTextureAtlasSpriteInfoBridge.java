package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingMethod;

public class MTextureAtlasSpriteInfoBridge
extends Mapping {
    private final MappingMethod texturePathMethod;

    public MTextureAtlasSpriteInfoBridge() {
        super(MappedClasses.zI);
        this.texturePathMethod = this.Y("texturePath", true, MappedClasses.zC, new Class[]{});
    }

    public Object getTexturePath(Object spriteInfo) {
        return this.texturePathMethod.invokeObject(spriteInfo, new Object[0]);
    }
}

