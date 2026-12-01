package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MRayTraceContext_FluidMode;
import gg.zeck.wrapper.Wrapper;

public class RayTraceContext$BlockMode
extends Wrapper {
    public RayTraceContext$BlockMode(Object handle) {
        super(handle);
    }

    public static RayTraceContext$BlockMode any() {
        return new RayTraceContext$BlockMode(MRayTraceContext_FluidMode.getAny(RayTraceContext$BlockMode.zeckInstance.getMappingsMapperCompat().rayTraceFluidMode));
    }

    public static RayTraceContext$BlockMode sourceOnly() {
        return new RayTraceContext$BlockMode(MRayTraceContext_FluidMode.getSourceOnly(RayTraceContext$BlockMode.zeckInstance.getMappingsMapperCompat().rayTraceFluidMode));
    }

    public static RayTraceContext$BlockMode none() {
        return new RayTraceContext$BlockMode(MRayTraceContext_FluidMode.getNone(RayTraceContext$BlockMode.zeckInstance.getMappingsMapperCompat().rayTraceFluidMode));
    }
}
