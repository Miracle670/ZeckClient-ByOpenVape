package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingMethod;
import gg.zeck.mapping.mappings.MEnumHandBridge;
import gg.zeck.ui.click.component.GuiComponent;

public class MRenderStateBuilder
extends Mapping {
    private static final String DRAW_WITH_SHADER = "drawWithShader";
    private final MappingMethod drawWithShaderMethod;

    public MRenderStateBuilder() {
        this(MEnumHandBridge.s());
    }

    private MRenderStateBuilder(int controlFlowState) {
        super(MappedClasses.ug);
        this.drawWithShaderMethod = this.registerStaticMethod(
                DRAW_WITH_SHADER, true, Void.TYPE, MappedClasses.qE);
        if (controlFlowState != 0) {
            GuiComponent.setLegacyComponentState(new GuiComponent[1]);
        }
    }

    public void drawWithShader(Object renderStateHandle) {
        this.drawWithShaderMethod.invokeVoid(null, renderStateHandle);
    }
}

