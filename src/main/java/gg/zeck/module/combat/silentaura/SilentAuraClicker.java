package gg.zeck.module.combat.silentaura;

import gg.zeck.Zeck;
import gg.zeck.click.ClickButton;
import gg.zeck.click.ClickEngine;
import gg.zeck.module.Category;
import gg.zeck.module.combat.ClickerMod;
import gg.zeck.module.combat.SilentAura;
import gg.zeck.module.combat.BlockHit;
import gg.zeck.value.BooleanValue;
import gg.zeck.wrapper.impl.EntityPlayerSP;

public class SilentAuraClicker
extends ClickerMod {
    private static final String CLICKER_NAME = "auraClicker";
    private final SilentAura silentAura;

    @Override
    public boolean isClickCycleBlocked() {
        if (!this.silentAura.isEnabled()) {
            return true;
        }
        return !this.silentAura.canClickAttack();
    }

    @Override
    public boolean shouldSimulateBlockHit(ClickEngine clickEngine, EntityPlayerSP player) {
        BlockHit blockHit = Zeck.INSTANCE.getModManager().getMod(BlockHit.class);
        return blockHit != null && blockHit.shouldBlock();
    }

    @Override
    public boolean isVisible() {
        return false;
    }

    public SilentAuraClicker(SilentAura silentAura) {
        super(CLICKER_NAME, 0, Category.NONE);
        this.silentAura = silentAura;
        ClickEngine clickEngine = new ClickEngine(ClickButton.LEFT, silentAura.getAttackRate(), silentAura.getLimitToItems(), silentAura.getAllowedItems(), silentAura.getRequireMouseDown(), null, new BooleanValue((Object)null, "", false), this);
        this.setClickEngine(clickEngine);
        this.setEnabled(true);
    }
}
