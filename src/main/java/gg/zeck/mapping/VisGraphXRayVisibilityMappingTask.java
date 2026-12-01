package gg.zeck.mapping;

import gg.zeck.Zeck;
import gg.zeck.event.impl.EventVisGraphComputeVisibility;
import gg.zeck.event.impl.EventVisGraphSetOpaqueCube;
import gg.zeck.mapping.EventInjectionSpec;
import gg.zeck.mapping.JavassistMappingTask;
import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.MappingMethod;

public class VisGraphXRayVisibilityMappingTask
extends JavassistMappingTask {
    private static final String VISIBILITY_RETURN_EXPRESSION = "($r) $event.getVisibility()";

    @Override
    public void transform() {
        MappingMethod computeVisibilityMethod = Zeck.INSTANCE.getMappings().visGraph.computeVisibilityMethod;
        EventInjectionSpec computeVisibilityInjection = new EventInjectionSpec(computeVisibilityMethod, EventVisGraphComputeVisibility.class);
        computeVisibilityInjection.setReturnExpression(VISIBILITY_RETURN_EXPRESSION);
        this.registerEventInjection(computeVisibilityInjection);
        MappingMethod setOpaqueCubeMethod = Zeck.INSTANCE.getMappings().visGraph.setOpaqueCubeMethod;
        EventInjectionSpec setOpaqueCubeInjection = new EventInjectionSpec(setOpaqueCubeMethod, EventVisGraphSetOpaqueCube.class);
        setOpaqueCubeInjection.setInsertBefore(true);
        this.registerEventInjection(setOpaqueCubeInjection);
    }

    public VisGraphXRayVisibilityMappingTask() {
        super(MappedClasses.VIS_GRAPH);
    }
}
