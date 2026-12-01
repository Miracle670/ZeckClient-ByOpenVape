package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class FogType
extends Wrapper {
    public static FogType noneOrSky() {
        return new FogType(FogType.zeckInstance.getMappingsMapperCompat().fogType.getNoneOrSky());
    }

    public FogType(Object wrappedObject) {
        super(wrappedObject);
    }

    public static FogType terrainOrWorld() {
        return new FogType(FogType.zeckInstance.getMappingsMapperCompat().fogType.getTerrainOrWorld());
    }
}
