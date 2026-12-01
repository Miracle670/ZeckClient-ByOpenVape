package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MRenderHelper;
import gg.zeck.utils.render.OpenGlBackendHolder;
import gg.zeck.wrapper.Wrapper;

public class RenderHelper
extends Wrapper {
    public RenderHelper(Object object) {
        super(object);
    }


    public static void s() {
        if (ForgeVersion.MC_1_17.d()) {
            return;
        }
        MRenderHelper.L(RenderHelper.zeckInstance.getMappingsMapperCompat().x);
    }

    public static void l() {
        if (ForgeVersion.MC_1_17.d()) {
            MRenderHelper.M(RenderHelper.zeckInstance.getMappingsMapperCompat().x);
            return;
        }
        if (ForgeVersion.MC_1_16_5.d()) {
            OpenGlBackendHolder.backend.pushMatrix();
            OpenGlBackendHolder.backend.rotate(-30.0f, 0.0f, 1.0f, 0.0f);
            OpenGlBackendHolder.backend.rotate(165.0f, 1.0f, 0.0f, 0.0f);
            RenderHelper.e();
            OpenGlBackendHolder.backend.popMatrix();
            return;
        }
        MRenderHelper.M(RenderHelper.zeckInstance.getMappingsMapperCompat().x);
    }

    public static void e() {
        if (ForgeVersion.MC_1_17.d()) {
            return;
        }
        MRenderHelper.Q(RenderHelper.zeckInstance.getMappingsMapperCompat().x);
    }
}

