package gg.zeck.unmap;

import gg.zeck.unmap.PropertyKey;

public final class PropertyContainerBooleanKeyB
extends PropertyKey<Boolean> {
    @Override
    public Boolean getDefaultValue() {
        return this.getFalseDefault();
    }

    Boolean getFalseDefault() {
        return false;
    }
}
