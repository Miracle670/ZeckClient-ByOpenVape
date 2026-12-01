package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

import java.util.Optional;
import org.jetbrains.annotations.Nullable;

public class Equippable
extends Wrapper {
    @Nullable
    public ResourceKey j() {
        Optional optional = this.T();
        if (optional.isPresent()) {
            return new ResourceKey(optional.get());
        }
        return null;
    }

    public Optional T() {
        return Equippable.zeckInstance.getMappings().C3.p(this.I);
    }

    public Equippable(Object object) {
        super(object);
    }


    public EntityEquipmentSlot m$src$Lgg_zeck_wrapper_impl_EntityEquipmentSlot_$bzr9md() {
        return new EntityEquipmentSlot(Equippable.zeckInstance.getMappings().C3.G(this.I));
    }
}

