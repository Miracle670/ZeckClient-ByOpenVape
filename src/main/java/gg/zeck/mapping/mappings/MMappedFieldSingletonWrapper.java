package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;

public class MMappedFieldSingletonWrapper
extends Mapping {
    private static final String HUMANOID_ARMOR_FIELD_NAME = "HUMANOID_ARMOR";
    private final MappingField humanoidArmorField;

    public MMappedFieldSingletonWrapper() {
        super(MappedClasses.Vf);
        this.humanoidArmorField = this.registerStaticField(HUMANOID_ARMOR_FIELD_NAME, true, MappedClasses.Vf);
    }

    public static MappingField getHumanoidArmorField(MMappedFieldSingletonWrapper mapping) {
        return mapping.humanoidArmorField;
    }
}

