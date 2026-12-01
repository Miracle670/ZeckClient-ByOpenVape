package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.mapping.InjectionParameterSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.ThreadBoundEventPostTickCallback;
import gg.zeck.mapping.ThreadBoundEventPreTickCallback;

public class ThreadBoundTickEventMappingTask
extends JavassistMappingTask {
    public ThreadBoundTickEventMappingTask() {
        super(MappedClasses.zY);
    }

    @Override
    public void transform() {
        ThreadBoundTickEventMappingTask.p(ThreadBoundEventPreTickCallback.class);
        ThreadBoundTickEventMappingTask.p(ThreadBoundEventPostTickCallback.class);
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().itemBucketUse.useMethod;
        MappingMethod mappingMethod2 = Zeck.INSTANCE.getMappings().CF.p;
        this.k(mappingMethod, mappingMethod2, ThreadBoundEventPreTickCallback.class.getName() + "#call", true, false, new InjectionParameterSpec[0]);
        this.k(mappingMethod, mappingMethod2, ThreadBoundEventPostTickCallback.class.getName() + "#call", false, false, new InjectionParameterSpec[0]);
    }
}
