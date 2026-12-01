package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MPotion;
import gg.zeck.wrapper.Wrapper;

import java.util.ArrayList;

public class Potion
extends Wrapper {
    public Potion(Object object) {
        super(object);
    }

    public boolean n() {
        if (ForgeVersion.MC_1_16_5.d()) {
            for (Object e : Potion.zeckInstance.getMappings().qU.W(this.I)) {
                PotionEffect potionEffect = new PotionEffect(e);
                if (potionEffect.i().p()) continue;
                return true;
            }
            return false;
        }
        return Potion.zeckInstance.getMappings().qU.E(this.I);
    }

    public int getId() {
        if (ForgeVersion.MC_1_16_5.d()) {
            return -1;
        }
        if (ForgeVersion.MC_1_12_2.d()) {
            return MPotion.R(Potion.zeckInstance.getMappings().qU, this.getObject());
        }
        return MPotion.g(Potion.zeckInstance.getMappings().qU, this.I);
    }

    public boolean isBadEffect() {
        return MPotion.u(Potion.zeckInstance.getMappings().qU, this.I);
    }

    public static Potion[] getPotionTypes() {
        if (ForgeVersion.MC_1_12_2.d()) {
            Iterable iterable = (Iterable)MPotion.x(Potion.zeckInstance.getMappings().qU);
            ArrayList<Potion> arrayList = new ArrayList<Potion>();
            arrayList.add(null);
            for (Object t : iterable) {
                Potion potion = new Potion(t);
                arrayList.add(potion);
            }
            return arrayList.toArray(new Potion[arrayList.size()]);
        }
        Object[] objectArray = MPotion.i(Potion.zeckInstance.getMappings().qU);
        Potion[] potionArray = new Potion[objectArray.length];
        for (int i = 0; i < objectArray.length; ++i) {
            potionArray[i] = new Potion(objectArray[i]);
        }
        return potionArray;
    }


    public int y() {
        if (ForgeVersion.MC_1_16_5.d()) {
            return -1;
        }
        return MPotion.H(Potion.zeckInstance.getMappings().qU, this.I);
    }

    public String y$src$Ljava_lang_String_$yl6pfj() {
        return MPotion.q(Potion.zeckInstance.getMappings().qU, this.I);
    }

    public static Potion getPotionById(int n) {
        if (ForgeVersion.MC_1_12_2.d()) {
            return new Potion(MPotion.Q(Potion.zeckInstance.getMappings().qU, n));
        }
        return Potion.getPotionTypes()[n];
    }
}

