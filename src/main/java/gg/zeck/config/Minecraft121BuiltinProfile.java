package gg.zeck.config;

import gg.zeck.module.blatant.AutoAnchor;
import gg.zeck.module.combat.AimAssist;
import gg.zeck.module.combat.Triggerbot;
import gg.zeck.module.combat.HitSwap;
import gg.zeck.module.combat.CrystalAura;
import gg.zeck.module.combat.Sprint;
import gg.zeck.module.utility.AutoTotem;
import gg.zeck.module.utility.WindCharge;
import gg.zeck.wrapper.impl.ForgeVersion;

public class Minecraft121BuiltinProfile
extends BuiltinProfile {
    private static final String PROFILE_NAME = "Modern PVP";

    @Override
    protected void configureModules() {
        this.selectModule(Triggerbot.class);
        this.selectModule(AimAssist.class);
        this.selectModule(HitSwap.class);
        this.selectModule(Sprint.class);
        this.selectModule(CrystalAura.class);
        this.selectModule(AutoTotem.class);
        this.selectModule(AutoAnchor.class);
        this.selectModule(WindCharge.class);
    }

    public Minecraft121BuiltinProfile() {
        super(PROFILE_NAME);
    }

    @Override
    public boolean isApplicable() {
        return ForgeVersion.MC_1_21_0.d();
    }
}
