package gg.zeck.mapping;

import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;

@Deprecated
public class DeprecatedNoopMappingTask
extends JavassistMappingTask {
    @Override
    public void transform() {
    }

    public DeprecatedNoopMappingTask() {
        super(MappedClasses.DC);
    }
}
