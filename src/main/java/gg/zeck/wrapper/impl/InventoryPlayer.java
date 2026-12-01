package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MInventoryPlayer;
import gg.zeck.wrapper.Wrapper;

import java.util.AbstractList;
import java.util.ArrayList;

public class InventoryPlayer
extends Wrapper {
    public void g(int n) {
        InventoryPlayer.zeckInstance.getMappings().v.A(this.I, n);
    }

    public ItemStack A() {
        return new ItemStack(MInventoryPlayer.N(InventoryPlayer.zeckInstance.getMappings().v, this.I));
    }

    public Object[] i() {
        if (ForgeVersion.MC_1_21_6.d()) {
            ArrayList<ItemStack> arrayList = new ArrayList<ItemStack>();
            for (Object e : InventoryListBridge.armor().getSlots()) {
                EquipmentSlotSet equipmentSlotSet = new EquipmentSlotSet(e);
                arrayList.add(this.c(equipmentSlotSet.d()));
            }
            return arrayList.toArray();
        }
        if (ForgeVersion.MC_1_12_2.d()) {
            AbstractList abstractList = MInventoryPlayer.S(InventoryPlayer.zeckInstance.getMappings().v, this.I);
            return abstractList.toArray();
        }
        return MInventoryPlayer.i(InventoryPlayer.zeckInstance.getMappings().v, this.I);
    }

    public InventoryPlayer(Object object) {
        super(object);
    }

    public Object[] M() {
        if (ForgeVersion.MC_1_12_2.d()) {
            AbstractList abstractList = InventoryPlayer.zeckInstance.getMappings().v.T(this.I);
            return abstractList.toArray();
        }
        return InventoryPlayer.zeckInstance.getMappings().v.X(this.I);
    }

    public ItemStack c(int n) {
        return new ItemStack(InventoryPlayer.zeckInstance.getMappings().v.N(this.I, n));
    }

    public int v() {
        return InventoryPlayer.zeckInstance.getMappings().v.s(this.I);
    }
}
