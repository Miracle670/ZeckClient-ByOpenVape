package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class SelectionContext
extends Wrapper {
    public SelectionContext(Object handle) {
        super(handle);
    }

    public static SelectionContext forEntity(Entity entity) {
        return new SelectionContext(SelectionContext.zeckInstance.getMappingsMapperCompat().selectionContext.forEntity(entity.getObject()));
    }
}
