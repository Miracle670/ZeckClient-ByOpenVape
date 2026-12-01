package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MTimer;
import gg.zeck.wrapper.Wrapper;

public class Timer
extends Wrapper {
    public float getTimerSpeed() {
        if (ForgeVersion.MC_1_12_2.d()) {
            float f = 50.0f;
            return f / Timer.zeckInstance.getMappings().hr.Z(this.I);
        }
        return MTimer.S(Timer.zeckInstance.getMappings().hr, this.I);
    }

    public void setTimerSpeed(float f) {
        if (ForgeVersion.MC_1_12_2.d()) {
            float f2 = 50.0f;
            MTimer.k(Timer.zeckInstance.getMappings().hr, this.I, f2 / f);
            return;
        }
        MTimer.y(Timer.zeckInstance.getMappings().hr, this.I, f);
    }

    public Timer(Object object) {
        super(object);
    }

    public float renderPartialTicks() {
        return MTimer.l(Timer.zeckInstance.getMappings().hr, this.I);
    }

    public float getElapsedPartialTicks() {
        return MTimer.H(Timer.zeckInstance.getMappings().hr, this.I);
    }
}

