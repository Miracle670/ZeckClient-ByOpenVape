package gg.zeck.wrapper.impl;

public class ItemBlock
extends Item {
    public Block C() {
        return new Block(ItemBlock.zeckInstance.getMappingsMapperCompat().hb.getBlock(this.I));
    }

    public ItemBlock(Object object) {
        super(object);
    }
}
