package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MPotionVersionRange;
import gg.zeck.wrapper.Wrapper;
import java.util.Set;

public class PotionVersionRange
extends Wrapper {
    public Set entrySet() {
        return (Set)MPotionVersionRange.getEntrySet(PotionVersionRange.zeckInstance.getMappingsMapperCompat().itemEnchantments, this.I);
    }

    public static PotionVersionRange empty() {
        return new PotionVersionRange(MPotionVersionRange.getEmpty(PotionVersionRange.zeckInstance.getMappingsMapperCompat().itemEnchantments));
    }

    public PotionVersionRange(Object handle) {
        super(handle);
    }
}
