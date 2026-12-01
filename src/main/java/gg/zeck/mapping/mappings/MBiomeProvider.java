package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;

public class MBiomeProvider
extends Mapping {
    private static String[] controlFlowState;

    public static void setControlFlowState(String[] state) {
        controlFlowState = state;
    }

    public MBiomeProvider() {
        super(MappedClasses.lq);
    }

    public static String[] getControlFlowState() {
        return controlFlowState;
    }

    static {
        if (MBiomeProvider.getControlFlowState() != null) {
            MBiomeProvider.setControlFlowState(new String[4]);
        }
    }
}
