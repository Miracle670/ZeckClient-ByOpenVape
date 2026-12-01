package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;

public class MBoundTickingBlockEntity
extends Mapping {
    private static final String BLOCK_ENTITY_FIELD_NAME = "blockEntity";
    private final MappingField blockEntityField;

    public MBoundTickingBlockEntity() {
        super(MappedClasses.BOUND_TICKING_BLOCK_ENTITY);
        this.blockEntityField = this.J(BLOCK_ENTITY_FIELD_NAME, true, MappedClasses.ZI);
    }

    public Object getBlockEntity(Object boundTickingBlockEntity) {
        return this.blockEntityField.getObject(boundTickingBlockEntity);
    }
}
