package gg.zeck.wrapper.impl;

public class EmptyDataComponentMap
extends DataComponentMap {
    public EmptyDataComponentMap(Object componentMapHandle) {
        super(componentMapHandle);
    }

    public static EmptyDataComponentMap create() {
        Object componentMapHandle = EmptyDataComponentMap.zeckInstance.getMappingsMapperCompat().emptyDataComponentMap
                .create(DataComponentMap.u().getObject());
        return new EmptyDataComponentMap(componentMapHandle);
    }
}
