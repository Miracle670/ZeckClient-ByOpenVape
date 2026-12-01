package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.mapping.MappingFieldBuilder;
import gg.zeck.wrapper.impl.ForgeVersion;

public class MGlStateManager_TextureState
extends Mapping {
    public final MappingField textureNameField;

    public MGlStateManager_TextureState() {
        super(MappedClasses.Zn);
        this.textureNameField = ((MappingFieldBuilder)this.fieldBuilder("textureName", Integer.TYPE)
                .setNameForVersion(ForgeVersion.MC_1_17.n(), "binding"))
                .buildField();
    }

    public int getTextureName(Object textureStateHandle) {
        return this.textureNameField.getInt(textureStateHandle);
    }

    public void setTextureName(Object textureStateHandle, int textureName) {
        this.textureNameField.setInt(textureStateHandle, textureName);
    }
}

