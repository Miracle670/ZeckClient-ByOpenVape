package gg.zeck.wrapper.impl;

import gg.zeck.Zeck;
import gg.zeck.ui.click.component.GuiComponent;
import gg.zeck.wrapper.impl.ResourceLocation;

public class ResourceLocationConstantPair {
    private static GuiComponent[] controlFlowState;

    public static void setControlFlowState(GuiComponent[] state) {
        controlFlowState = state;
    }

    public static ResourceLocation getItems() {
        return new ResourceLocation(Zeck.INSTANCE.getMappingsMapperCompat().resourceLocationConstants.getItems());
    }

    public static GuiComponent[] getControlFlowState() {
        return controlFlowState;
    }

    public static ResourceLocation getGui() {
        return new ResourceLocation(Zeck.INSTANCE.getMappingsMapperCompat().resourceLocationConstants.getGui());
    }

    static {
        if (ResourceLocationConstantPair.getControlFlowState() != null) {
            ResourceLocationConstantPair.setControlFlowState(new GuiComponent[3]);
        }
    }
}
