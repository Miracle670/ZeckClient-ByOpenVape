package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ForgeEvent
extends Wrapper {
    public void setCancelled(boolean bl) {
        ForgeEvent.zeckInstance.getMappingsMapperCompat().forgeEvent.setCanceled(this.getObject(), bl);
    }

    public ForgeEvent(Object object) {
        super(object);
    }
}
