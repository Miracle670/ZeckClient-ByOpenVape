package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;

public class MLanguageStateBridge
extends Mapping {
    private static int[] controlFlowState;

    public static void setLanguageControlFlowState(int[] state) {
        controlFlowState = state;
    }

    public MLanguageStateBridge() {
        super(MappedClasses.FN);
    }

    public static int[] getLanguageControlFlowState() {
        return controlFlowState;
    }

    static {
        if (MLanguageStateBridge.getLanguageControlFlowState() == null) {
            MLanguageStateBridge.setLanguageControlFlowState(new int[3]);
        }
    }
}
