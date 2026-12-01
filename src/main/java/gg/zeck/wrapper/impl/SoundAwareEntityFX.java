package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MSoundAwareEntityFX;

public class SoundAwareEntityFX
extends EntityFX {
    public EnumParticleTypes Z$src$Lgg_zeck_wrapper_impl_EnumParticleTypes_$1aa3947() {
        return new EnumParticleTypes(MSoundAwareEntityFX.b(SoundAwareEntityFX.zeckInstance.getMappings().R4, this.I));
    }

    public void O(Entity entity) {
        MSoundAwareEntityFX.u(SoundAwareEntityFX.zeckInstance.getMappings().R4, this.I, entity.getObject());
    }

    public Entity M$src$Lgg_zeck_wrapper_impl_Entity_$1791qxt() {
        return new Entity(MSoundAwareEntityFX.q(SoundAwareEntityFX.zeckInstance.getMappings().R4, this.I));
    }

    public SoundAwareEntityFX(Object object) {
        super(object);
    }
}

