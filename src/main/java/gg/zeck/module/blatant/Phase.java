package gg.zeck.module.blatant;

import gg.zeck.module.Category;
import gg.zeck.module.Mod;
import gg.zeck.module.blatant.phase.HypixelPhase;
import gg.zeck.value.SubModuleValue;
import java.awt.Color;

@Deprecated
public class Phase
extends Mod {
    private final SubModuleValue antiCheatSubModule = new HypixelPhase(this, "AntiCheat").getSelectionValue();

    @Override
    public boolean isBlatantMod() {
        return true;
    }

    public Phase() {
        super("Phase", new Color(73, 208, 176).getRGB(), Category.OTHER, "Phase/Clip through walls.");
    }
}
