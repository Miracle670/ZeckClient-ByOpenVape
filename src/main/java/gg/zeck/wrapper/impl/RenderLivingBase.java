package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MRenderLivingBase;

import java.nio.FloatBuffer;
import java.util.List;

public class RenderLivingBase<T extends EntityLivingBase>
extends Render<T> {
    public ModelBipedSkeletonBridge getMainModel() {
        return new ModelBipedSkeletonBridge(MRenderLivingBase.x(RenderLivingBase.zeckInstance.getMappingsMapperCompat().CP, this.I));
    }

    public List<Object> getLayerRenderers() {
        return (List)MRenderLivingBase.i(RenderLivingBase.zeckInstance.getMappingsMapperCompat().CP, this.I);
    }

    public RenderLivingBase(Object object) {
        super(object);
    }

    public void setLayerRenderers(List list) {
        MRenderLivingBase.O(RenderLivingBase.zeckInstance.getMappingsMapperCompat().CP, this.I, list);
    }

    public FloatBuffer P() {
        return MRenderLivingBase.y(RenderLivingBase.zeckInstance.getMappingsMapperCompat().CP, this.I);
    }
}

