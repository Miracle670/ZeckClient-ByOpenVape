package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;

public class MPlayerDiggingAction
extends Mapping {
    private static final String RELEASE_USE_ITEM_FIELD_NAME = "RELEASE_USE_ITEM";
    private final MappingField releaseUseItemField;

    public MPlayerDiggingAction() {
        super(MappedClasses.FL);
        this.releaseUseItemField = this.registerStaticField(RELEASE_USE_ITEM_FIELD_NAME, true, MappedClasses.FL);
    }

    public Object getReleaseUseItem() {
        return this.releaseUseItemField.getObject(null);
    }
}

