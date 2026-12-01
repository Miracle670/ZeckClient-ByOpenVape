package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MEntityRemovalReason;
import gg.zeck.wrapper.Wrapper;

public class EntityRemovalReason
extends Wrapper {
    public static EntityRemovalReason U() {
        return new EntityRemovalReason(MEntityRemovalReason.U(EntityRemovalReason.zeckInstance.getMappingsMapperCompat().h));
    }

    public static EntityRemovalReason X() {
        return new EntityRemovalReason(MEntityRemovalReason.N(EntityRemovalReason.zeckInstance.getMappingsMapperCompat().h));
    }

    public static EntityRemovalReason c() {
        return new EntityRemovalReason(MEntityRemovalReason.Z(EntityRemovalReason.zeckInstance.getMappingsMapperCompat().h));
    }

    public EntityRemovalReason(Object object) {
        super(object);
    }

    public static EntityRemovalReason K() {
        return new EntityRemovalReason(MEntityRemovalReason.k(EntityRemovalReason.zeckInstance.getMappingsMapperCompat().h));
    }

    public static EntityRemovalReason P() {
        return new EntityRemovalReason(MEntityRemovalReason.i(EntityRemovalReason.zeckInstance.getMappingsMapperCompat().h));
    }
}

