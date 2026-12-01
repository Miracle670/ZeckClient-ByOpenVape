package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MDataComponents;
import gg.zeck.wrapper.Wrapper;

public class DataComponents
extends Wrapper {
    public DataComponents(Object object) {
        super(object);
    }

    public static DataComponentType E() {
        return new DataComponentType(MDataComponents.E(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType V() {
        return new DataComponentType(MDataComponents.m(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType l() {
        return new DataComponentType(MDataComponents.T(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType X() {
        return new DataComponentType(MDataComponents.e(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType p() {
        return new DataComponentType(MDataComponents.L(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType k() {
        return new DataComponentType(MDataComponents.F(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType d() {
        return new DataComponentType(MDataComponents.a(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType F() {
        return new DataComponentType(MDataComponents.y(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType T() {
        return new DataComponentType(MDataComponents.M(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType o() {
        return new DataComponentType(MDataComponents.h(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType R() {
        return new DataComponentType(MDataComponents.O(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType t() {
        return new DataComponentType(MDataComponents.I(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType O() {
        return new DataComponentType(MDataComponents.z(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }

    public static DataComponentType I() {
        return new DataComponentType(MDataComponents.b(DataComponents.zeckInstance.getMappingsMapperCompat().q5));
    }
}

