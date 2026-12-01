package gg.zeck.module.control;

import gg.zeck.event.impl.SyntheticAttackRequestEvent;

public class SyntheticAttackCancellationAdapter
implements AttackCancellationAdapter {
    private final SyntheticAttackRequestEvent attackRequestEvent;

    @Override
    public void setCancelled(boolean cancelled) {
        this.attackRequestEvent.setCancelled(cancelled);
    }

    public SyntheticAttackCancellationAdapter(SyntheticAttackRequestEvent attackRequestEvent) {
        this.attackRequestEvent = attackRequestEvent;
    }
}

