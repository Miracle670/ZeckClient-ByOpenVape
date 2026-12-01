package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;

public class MDefaultVertexFormats
extends Mapping {
    private static final String POSITION_COLOR_FIELD_NAME = "POSITION_COLOR";
    private final MappingField positionColorField;

    public static Object getPositionColor(MDefaultVertexFormats mapping) {
        return mapping.readPositionColor();
    }

    private Object readPositionColor() {
        return this.positionColorField.getObject(null);
    }

    public MDefaultVertexFormats() {
        super(MappedClasses.Yo);
        this.positionColorField = this.registerStaticField(POSITION_COLOR_FIELD_NAME, true, MappedClasses.zG);
    }
}

