package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MGlyphProvider;
import gg.zeck.wrapper.Wrapper;

public class GlyphProvider
extends Wrapper {
    public GlyphProvider(Object handle) {
        super(handle);
    }

    public FontGlyph getGlyph(int codePoint) {
        return new FontGlyph(MGlyphProvider.getGlyph(GlyphProvider.zeckInstance.getMappingsMapperCompat().glyphSource, this.I, codePoint));
    }
}
