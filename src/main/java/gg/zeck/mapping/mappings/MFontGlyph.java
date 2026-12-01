package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingMethod;

public class MFontGlyph
extends Mapping {
    private static final String INFO_METHOD_NAME = "info";
    private final MappingMethod infoMethod;

    public MFontGlyph() {
        super(MappedClasses.qd);
        this.infoMethod = this.Y(INFO_METHOD_NAME, true, MappedClasses.g, new Class[]{});
    }

    public Object getInfo(Object fontGlyph) {
        return this.infoMethod.invokeObject(fontGlyph, new Object[0]);
    }
}

