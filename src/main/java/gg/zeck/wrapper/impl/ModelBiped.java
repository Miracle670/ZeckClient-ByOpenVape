package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MModelBiped;

public class ModelBiped
extends ModelBipedSkeletonBridge {
    public ModelBiped(Object object) {
        super(object);
    }

    public ModelRenderer getBipedLeftArm() {
        return new ModelRenderer(MModelBiped.j(ModelBiped.zeckInstance.getMappingsMapperCompat().Ct, this.I));
    }

    public ModelRenderer getBipedLeftLeg() {
        return new ModelRenderer(MModelBiped.k(ModelBiped.zeckInstance.getMappingsMapperCompat().Ct, this.I));
    }

    public ModelRenderer getBipedRightLeg() {
        return new ModelRenderer(MModelBiped.J(ModelBiped.zeckInstance.getMappingsMapperCompat().Ct, this.I));
    }

    public ModelRenderer getBipedRightArm() {
        return new ModelRenderer(MModelBiped.R(ModelBiped.zeckInstance.getMappingsMapperCompat().Ct, this.I));
    }

    public ModelRenderer Z() {
        return new ModelRenderer(MModelBiped.a(ModelBiped.zeckInstance.getMappingsMapperCompat().Ct, this.I));
    }

    public ModelRenderer F() {
        return new ModelRenderer(MModelBiped.x(ModelBiped.zeckInstance.getMappingsMapperCompat().Ct, this.I));
    }
}

