package gg.zeck.wrapper.impl;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.mappings.MBiome;
import gg.zeck.wrapper.Wrapper;

import java.util.Optional;

public class Biome
extends Wrapper {
    private static final String b = "Unknown";

    public String n() {
        if (ForgeVersion.MC_1_20_6.d()) {
            Optional optional;
            ResourceKey resourceKey;
            if (this.isInstance(MappedClasses.Vo) && !(resourceKey = new ResourceKey((optional = new Holder(this.I).f()).orElse(null))).isNull()) {
                return resourceKey.getLocation().getResourcePath();
            }
            return b;
        }
        if (ForgeVersion.MC_1_16_5.d()) {
            BiomeRegistryName biomeRegistryName = new BiomeRegistryName(MBiome.getCategory(Biome.zeckInstance.getMappings().Rm, this.I));
            return biomeRegistryName.n();
        }
        return Biome.zeckInstance.getMappings().Rm.getBiomeName(this.I);
    }

    public Biome(Object object) {
        super(object);
    }

}

