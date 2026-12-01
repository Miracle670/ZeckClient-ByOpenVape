package gg.zeck.module.combat.aimassist;

import gg.zeck.Zeck;

public class AimAssistWorkerThread
extends Thread {
    private final AimAssistTargetingSubModule targetingSubModule;

    @Override
    public void run() {
        while (!Zeck.INSTANCE.isEnabled()) {
            try {
                Thread.sleep(1L);
                if (!this.targetingSubModule.isEnabled() || !this.targetingSubModule.isSelectedSubModule()) continue;
                AimAssistTargetingSubModule.runWorkerTick(this.targetingSubModule);
            }
            catch (Exception ignored) {}
        }
    }

    public AimAssistWorkerThread(AimAssistTargetingSubModule targetingSubModule) {
        this.targetingSubModule = targetingSubModule;
    }
}

