package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class WorldNameable
extends Wrapper {
    public ITextComponent getDisplayName() {
        return new ITextComponent(WorldNameable.zeckInstance.getMappingsMapperCompat().Dm.A(this.I));
    }

    public boolean hasCustomName() {
        return WorldNameable.zeckInstance.getMappingsMapperCompat().Dm.V(this.I);
    }

    public String getName() {
        if (ForgeVersion.MC_1_16_5.d()) {
            ITextComponent iTextComponent = new ITextComponent(WorldNameable.zeckInstance.getMappingsMapperCompat().Dm.s(this.I));
            return iTextComponent.getFormattedText();
        }
        return WorldNameable.zeckInstance.getMappingsMapperCompat().Dm.L(this.I);
    }

    public WorldNameable(Object object) {
        super(object);
    }
}
