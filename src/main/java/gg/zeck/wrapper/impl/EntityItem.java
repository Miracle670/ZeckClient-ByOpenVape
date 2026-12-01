package gg.zeck.wrapper.impl;

public class EntityItem
extends Entity {
    public ItemStack getItemStack() {
        return new ItemStack(EntityItem.zeckInstance.getMappings().entityItem.getItem(this.I));
    }

    public EntityItem(Object entityItemHandle) {
        super(entityItemHandle);
    }
}
