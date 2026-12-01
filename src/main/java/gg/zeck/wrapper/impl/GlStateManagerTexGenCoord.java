package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class GlStateManagerTexGenCoord
extends Wrapper {
    public GlStateManagerTexGenCoord(Object coordinateHandle) {
        super(coordinateHandle);
    }

    public static GlStateManagerTexGenCoord none() {
        return new GlStateManagerTexGenCoord(
                GlStateManagerTexGenCoord.zeckInstance.getMappingsMapperCompat().glTexGenCoord.getNone());
    }

    public static GlStateManagerTexGenCoord server() {
        return new GlStateManagerTexGenCoord(
                GlStateManagerTexGenCoord.zeckInstance.getMappingsMapperCompat().glTexGenCoord.getServer());
    }

    public static GlStateManagerTexGenCoord client() {
        return new GlStateManagerTexGenCoord(
                GlStateManagerTexGenCoord.zeckInstance.getMappingsMapperCompat().glTexGenCoord.getClient());
    }
}
