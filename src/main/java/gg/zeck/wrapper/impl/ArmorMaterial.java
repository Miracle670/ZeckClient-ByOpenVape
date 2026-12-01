package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MArmorMaterial;
import gg.zeck.wrapper.Wrapper;

public class ArmorMaterial
extends Wrapper {
    public static ArmorMaterial gold() {
        return new ArmorMaterial(MArmorMaterial.getGold(ArmorMaterial.zeckInstance.getMappingsMapperCompat().e));
    }

    public static ArmorMaterial iron() {
        return new ArmorMaterial(MArmorMaterial.getIron(ArmorMaterial.zeckInstance.getMappingsMapperCompat().e));
    }

    public static ArmorMaterial chain() {
        return new ArmorMaterial(MArmorMaterial.getChain(ArmorMaterial.zeckInstance.getMappingsMapperCompat().e));
    }

    public static ArmorMaterial leather() {
        return new ArmorMaterial(MArmorMaterial.getLeather(ArmorMaterial.zeckInstance.getMappingsMapperCompat().e));
    }

    public ArmorMaterial(Object wrappedObject) {
        super(wrappedObject);
    }

    public static ArmorMaterial diamond() {
        return new ArmorMaterial(MArmorMaterial.getDiamond(ArmorMaterial.zeckInstance.getMappingsMapperCompat().e));
    }
}
