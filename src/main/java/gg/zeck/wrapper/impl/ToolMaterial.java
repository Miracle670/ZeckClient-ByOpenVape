package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MItem_ToolMaterial;
import gg.zeck.wrapper.Wrapper;

public class ToolMaterial
extends Wrapper {
    public float I() {
        return MItem_ToolMaterial.j(ToolMaterial.zeckInstance.getMappings().Re, this.I);
    }

    public static ToolMaterial S() {
        return new ToolMaterial(MItem_ToolMaterial.H(ToolMaterial.zeckInstance.getMappings().Re));
    }

    public static ToolMaterial u() {
        return new ToolMaterial(MItem_ToolMaterial.r(ToolMaterial.zeckInstance.getMappings().Re));
    }

    public ToolMaterial(Object object) {
        super(object);
    }

    public static ToolMaterial f() {
        return new ToolMaterial(MItem_ToolMaterial.U(ToolMaterial.zeckInstance.getMappings().Re));
    }

    public static ToolMaterial I$src$Lgg_zeck_wrapper_impl_ToolMaterial_$3t5lsk() {
        return new ToolMaterial(MItem_ToolMaterial.M(ToolMaterial.zeckInstance.getMappings().Re));
    }
}

