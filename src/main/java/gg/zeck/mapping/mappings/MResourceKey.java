package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;
import gg.zeck.mapping.MappingFieldBuilder;
import gg.zeck.wrapper.impl.ForgeVersion;

public class MResourceKey
extends Mapping {
    private final MappingField locationField;

    public MResourceKey() {
        super(MappedClasses.qB);
        this.locationField = ((MappingFieldBuilder)this.fieldBuilder("location", MappedClasses.zC).setNameForVersion(ForgeVersion.MC_1_21_11.n(), "identifier")).buildField();
    }

    public static Object getLocation(MResourceKey mapping, Object resourceKey) {
        return mapping.readLocation(resourceKey);
    }

    private Object readLocation(Object resourceKey) {
        return this.locationField.getObject(resourceKey);
    }
}

