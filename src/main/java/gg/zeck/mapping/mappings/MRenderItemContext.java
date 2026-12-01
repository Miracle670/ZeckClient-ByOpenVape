package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;

public class MRenderItemContext
extends Mapping {
    private static final String GUI_FIELD_NAME = "GUI";
    private final MappingField guiField;

    public static Object getGui(MRenderItemContext mapping) {
        return mapping.readGui();
    }

    public MRenderItemContext() {
        super(MappedClasses.YK);
        this.guiField = this.registerStaticField(GUI_FIELD_NAME, true, MappedClasses.YK);
    }

    private Object readGui() {
        return this.guiField.getObject(null);
    }
}

