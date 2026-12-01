package gg.zeck.wrapper.impl;

public class ItemFood
extends Item {
    public float getSaturation() {
        return ItemFood.zeckInstance.getMappings().itemFood.getSaturation(this.I);
    }

    public ItemFood(Object wrappedObject) {
        super(wrappedObject);
    }

    public int getNutrition() {
        return ItemFood.zeckInstance.getMappings().itemFood.getNutrition(this.I);
    }
}
