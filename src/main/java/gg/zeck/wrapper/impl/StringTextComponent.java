package gg.zeck.wrapper.impl;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.wrapper.Wrapper;

public class StringTextComponent
extends Wrapper {

    public StringTextComponent(Object componentHandle) {
        super(componentHandle);
    }

    public TextComponentTranslation getItemStackRenderState() {
        Object renderStateHandle = StringTextComponent.zeckInstance.getMappingsMapperCompat().stringTextComponentBridge
                .getItemStackRenderState(this.I);
        return new TextComponentTranslation(renderStateHandle);
    }

    public String getName() {
        if (MappedClasses.DE != null && ForgeVersion.MC_26_1.d()) {
            return "";
        }
        return StringTextComponent.zeckInstance.getMappingsMapperCompat().stringTextComponentBridge.getName(this.I);
    }
}

