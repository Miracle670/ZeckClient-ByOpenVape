package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.mapping.MappingMethod;

public class MBlockStateContainerBridge
extends Mapping {
    private final MappingMethod getOrUpdateMethod;
    private final MappingField textureViewField;

    public Object getTextureView(Object atlas) {
        return this.textureViewField.getObject(atlas);
    }

    public Object getOrUpdate(Object atlas, Object renderState) {
        return this.getOrUpdateMethod.invokeObject(atlas, renderState);
    }

    public MBlockStateContainerBridge() {
        super(MappedClasses.uF);
        this.getOrUpdateMethod = this.Y("getOrUpdate", true, MappedClasses.uC, new Class[]{MappedClasses.zE});
        this.textureViewField = this.J("textureView", true, MappedClasses.GPU_TEXTURE_VIEW);
    }
}

