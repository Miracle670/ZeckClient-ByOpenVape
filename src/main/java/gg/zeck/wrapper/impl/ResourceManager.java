package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;
import java.util.Collection;

public class ResourceManager
extends Wrapper {
    public Collection<String> getSelectedIds() {
        return (Collection)ResourceManager.zeckInstance.getMappingsMapperCompat().packRepository.getSelectedIds(this.I);
    }

    public ResourceManager(Object handle) {
        super(handle);
    }
}
