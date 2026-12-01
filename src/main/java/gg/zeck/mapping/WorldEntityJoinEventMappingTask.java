package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventEntityJoinWorld;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.wrapper.impl.ForgeVersion;

public class WorldEntityJoinEventMappingTask
extends JavassistMappingTask {
    @Override
    public void transform() {
        MappingMethod mappingMethod = Zeck.INSTANCE.getMappings().Cy.q;
        String string = ForgeVersion.MC_1_20_6.d() ? "$1" : "$2";
        this.c(mappingMethod, EventEntityJoinWorld.class, string);
    }

    public WorldEntityJoinEventMappingTask() {
        super(MappedClasses.Z);
    }

}

