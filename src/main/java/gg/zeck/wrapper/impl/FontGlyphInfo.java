package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class FontGlyphInfo
extends Wrapper {
    public float getShadowOffset() {
        return FontGlyphInfo.zeckInstance.getMappingsMapperCompat().hZ.getShadowOffset(this.I);
    }

    public FontGlyphInfo(Object wrappedObject) {
        super(wrappedObject);
    }

    public float getBoldOffset() {
        return FontGlyphInfo.zeckInstance.getMappingsMapperCompat().hZ.getBoldOffset(this.I);
    }

    public float getAdvance(boolean bold) {
        return FontGlyphInfo.zeckInstance.getMappingsMapperCompat().hZ.getAdvance(this.I, bold);
    }

    public float getAdvance() {
        return FontGlyphInfo.zeckInstance.getMappingsMapperCompat().hZ.getAdvance(this.I);
    }
}
