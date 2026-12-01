package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MDeltaTracker;
import gg.zeck.wrapper.Wrapper;

public class DeltaTracker
extends Wrapper {
    public float getGameTimeDeltaPartialTick(boolean runsNormally) {
        return MDeltaTracker.getGameTimeDeltaPartialTick(DeltaTracker.zeckInstance.getMappingsMapperCompat().deltaTracker, this.I, runsNormally);
    }

    public DeltaTracker(Object handle) {
        super(handle);
    }

    public float getGameTimeDeltaTicks() {
        return MDeltaTracker.getGameTimeDeltaTicks(DeltaTracker.zeckInstance.getMappingsMapperCompat().deltaTracker, this.I);
    }
}
