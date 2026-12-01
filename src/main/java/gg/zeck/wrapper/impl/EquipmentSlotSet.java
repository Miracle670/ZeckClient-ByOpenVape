package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MEquipmentSlotSet;
import gg.zeck.wrapper.Wrapper;

public class EquipmentSlotSet
extends Wrapper {
    public int d() {
        return MEquipmentSlotSet.e(EquipmentSlotSet.zeckInstance.getMappingsMapperCompat().Ro, this.I);
    }

    public static EquipmentSlotSet n() {
        return new EquipmentSlotSet(MEquipmentSlotSet.e(EquipmentSlotSet.zeckInstance.getMappingsMapperCompat().Ro));
    }

    public static EquipmentSlotSet T(int slot) {
        switch (slot) {
            case 0:
                return EquipmentSlotSet.k();
            case 1:
                return EquipmentSlotSet.q();
            case 2:
                return EquipmentSlotSet.o();
            case 3:
                return EquipmentSlotSet.n();
            case 4:
                return EquipmentSlotSet.j();
            case 5:
                return EquipmentSlotSet.U();
            default:
                return null;
        }
    }

    public static EquipmentSlotSet q() {
        return new EquipmentSlotSet(MEquipmentSlotSet.P(EquipmentSlotSet.zeckInstance.getMappingsMapperCompat().Ro));
    }

    public static EquipmentSlotSet U() {
        return new EquipmentSlotSet(MEquipmentSlotSet.T(EquipmentSlotSet.zeckInstance.getMappingsMapperCompat().Ro));
    }

    public static EquipmentSlotSet o() {
        return new EquipmentSlotSet(MEquipmentSlotSet.s(EquipmentSlotSet.zeckInstance.getMappingsMapperCompat().Ro));
    }


    public static EquipmentSlotSet k() {
        return new EquipmentSlotSet(MEquipmentSlotSet.r(EquipmentSlotSet.zeckInstance.getMappingsMapperCompat().Ro));
    }

    public MappedFieldSingletonWrapper y() {
        return new MappedFieldSingletonWrapper(MEquipmentSlotSet.a(EquipmentSlotSet.zeckInstance.getMappingsMapperCompat().Ro, this.I));
    }

    public static EquipmentSlotSet j() {
        return new EquipmentSlotSet(MEquipmentSlotSet.t(EquipmentSlotSet.zeckInstance.getMappingsMapperCompat().Ro));
    }

    public EquipmentSlotSet(Object object) {
        super(object);
    }
}
