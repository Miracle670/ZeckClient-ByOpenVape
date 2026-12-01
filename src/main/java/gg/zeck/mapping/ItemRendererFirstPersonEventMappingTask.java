package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventRenderItemInFirstPerson;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;

public class ItemRendererFirstPersonEventMappingTask
extends JavassistMappingTask {
    private static final String c = "$0, $1";

    @Override
    public void transform() {
        this.c(Zeck.INSTANCE.getMappings().qE.S, EventRenderItemInFirstPerson.class, c);
    }

    public ItemRendererFirstPersonEventMappingTask() {
        super(MappedClasses.zN);
    }
}
