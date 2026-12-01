package gg.zeck.config;

import gg.zeck.module.blatant.Backtrack;
import gg.zeck.module.combat.AimAssist;
import gg.zeck.module.combat.LeftClicker;
import gg.zeck.module.combat.Sprint;
import gg.zeck.module.combat.JumpReset;
import gg.zeck.module.combat.HitSelect;
import gg.zeck.wrapper.impl.ForgeVersion;

public class BuiltinProfileState
extends BuiltinProfile {
    private static final String PROFILE_NAME = "Classic PVP";

    @Override
    protected void configureModules() {
        this.selectModule(AimAssist.class);
        this.selectModule(LeftClicker.class);
        this.selectModule(JumpReset.class);
        this.selectModule(HitSelect.class);
        this.selectModule(Sprint.class);
        this.selectModule(Backtrack.class);
    }

    @Override
    public boolean isApplicable() {
        return !ForgeVersion.MC_1_21_0.d();
    }

    public BuiltinProfileState() {
        super(PROFILE_NAME);
    }

}

