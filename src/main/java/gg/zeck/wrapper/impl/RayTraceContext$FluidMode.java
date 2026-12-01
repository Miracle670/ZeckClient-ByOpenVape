package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MRayTraceContext_BlockMode;
import gg.zeck.wrapper.Wrapper;

public class RayTraceContext$FluidMode
extends Wrapper {
    public static RayTraceContext$FluidMode visual() {
        return new RayTraceContext$FluidMode(MRayTraceContext_BlockMode.getVisual(RayTraceContext$FluidMode.zeckInstance.getMappingsMapperCompat().rayTraceBlockMode));
    }

    public RayTraceContext$FluidMode(Object handle) {
        super(handle);
    }

    public static RayTraceContext$FluidMode outline() {
        return new RayTraceContext$FluidMode(MRayTraceContext_BlockMode.getOutline(RayTraceContext$FluidMode.zeckInstance.getMappingsMapperCompat().rayTraceBlockMode));
    }

    public static RayTraceContext$FluidMode collider() {
        return new RayTraceContext$FluidMode(MRayTraceContext_BlockMode.getCollider(RayTraceContext$FluidMode.zeckInstance.getMappingsMapperCompat().rayTraceBlockMode));
    }
}
