package gg.zeck.module.render.proj;

import gg.zeck.wrapper.impl.Entity;
import gg.zeck.wrapper.impl.EntityEnderPearl;

public class EnderPearlProjectileBridge
extends EntityEnderPearl {
    public EnderPearlProjectileBridge(Object handle) {
        super(handle);
    }

    public Entity getOwnerEntity() {
        Object ownerHandle = EnderPearlProjectileBridge.zeckInstance.getMappings()
                .enderPearlProjectileBridge.getOwner(this.getObject());
        return new Entity(ownerHandle);
    }
}
