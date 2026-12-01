package gg.zeck.module.render.pearl;

import gg.zeck.wrapper.impl.Entity;

public class PearlEspEnderPearlEntityWrapper
extends Entity {
    public PearlEspEnderPearlEntityWrapper(Object handle) {
        super(handle);
    }

    public int getAgeTicks() {
        return PearlEspEnderPearlEntityWrapper.zeckInstance.getMappings().entityEnderPearl.getFuse(this.I);
    }
}
