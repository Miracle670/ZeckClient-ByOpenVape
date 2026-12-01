package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class FoodProperties
extends Wrapper {
    public FoodProperties(Object wrappedObject) {
        super(wrappedObject);
    }

    public boolean canAlwaysEat() {
        return FoodProperties.zeckInstance.getMappingsMapperCompat().foodProperties.canAlwaysEat(this.getObject());
    }

    public int getNutrition() {
        return FoodProperties.zeckInstance.getMappingsMapperCompat().foodProperties.getNutrition(this.getObject());
    }

    public float getSaturation() {
        return FoodProperties.zeckInstance.getMappingsMapperCompat().foodProperties.getSaturation(this.getObject());
    }
}
