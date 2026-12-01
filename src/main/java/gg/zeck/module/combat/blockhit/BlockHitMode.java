package gg.zeck.module.combat.blockhit;

import gg.zeck.module.Mod;
import gg.zeck.module.SubModule;
import gg.zeck.module.combat.BlockHit;

public abstract class BlockHitMode
extends SubModule<BlockHit> {
    public boolean shouldBlock() {
        return false;
    }

    public abstract boolean isBlocking();

    public BlockHitMode(Mod parent, String name) {
        super(parent, name);
    }
}
