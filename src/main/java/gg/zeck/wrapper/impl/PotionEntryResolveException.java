package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.impl.PotionEntry;

public class PotionEntryResolveException
extends Exception {
    private final PotionEntry potionEntry;

    public PotionEntry getPotionEntry() {
        return this.potionEntry;
    }

    public PotionEntryResolveException(PotionEntry potionEntry) {
        this.potionEntry = potionEntry;
    }
}
