package gg.zeck.input;

import gg.zeck.module.control.ModuleControlClaim;

public class MouseButtonInputLock
extends ModuleControlClaim {
    public void unlock() {
        this.clearClaimed();
    }

    public void lock() {
        this.markClaimed();
    }

    public boolean isLocked() {
        return this.isClaimed();
    }
}
