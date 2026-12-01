package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class Material
extends Wrapper {
    private static Material air;
    private static Material water;
    private static Material vine;

    public boolean isReplaceable() {
        return Material.zeckInstance.getMappingsMapperCompat().Cn.isReplaceable(this.I);
    }


    public static Material vine() {
        if (vine == null) {
            vine = new Material(Material.zeckInstance.getMappingsMapperCompat().Cn.getVine());
        }
        return vine;
    }

    public boolean isToolNotRequired() {
        if (ForgeVersion.MC_1_16_5.d()) {
            return false;
        }
        return Material.zeckInstance.getMappingsMapperCompat().Cn.isToolNotRequired(this.I);
    }

    public static Material air() {
        if (air == null) {
            air = new Material(Material.zeckInstance.getMappingsMapperCompat().Cn.getAir());
        }
        return air;
    }

    public static Material water() {
        if (water == null) {
            water = new Material(Material.zeckInstance.getMappingsMapperCompat().Cn.getWater());
        }
        return water;
    }

    public static Material fire() {
        return new Material(Material.zeckInstance.getMappingsMapperCompat().Cn.getFire());
    }

    public boolean isLiquid() {
        return Material.zeckInstance.getMappingsMapperCompat().Cn.isLiquid(this.I);
    }

    public Material(Object object) {
        super(object);
    }

    public boolean blocksMovement() {
        return Material.zeckInstance.getMappingsMapperCompat().Cn.blocksMovement(this.I);
    }

    public boolean isSolid() {
        return Material.zeckInstance.getMappingsMapperCompat().Cn.isSolid(this.I);
    }
}

