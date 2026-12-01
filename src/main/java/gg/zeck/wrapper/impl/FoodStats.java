package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MFoodStats;
import gg.zeck.wrapper.Wrapper;

public class FoodStats
extends Wrapper {
    public int getFoodLevel() {
        return MFoodStats.getFoodLevel(FoodStats.zeckInstance.getMappingsMapperCompat().DJ, this.I);
    }

    public FoodStats(Object wrappedObject) {
        super(wrappedObject);
    }
}
