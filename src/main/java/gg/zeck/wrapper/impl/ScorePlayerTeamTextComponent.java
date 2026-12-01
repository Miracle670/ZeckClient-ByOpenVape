package gg.zeck.wrapper.impl;

import gg.zeck.Zeck;
import gg.zeck.mapping.mappings.MStringTextComponent;

public class ScorePlayerTeamTextComponent
extends MutableTextComponent {
    public ScorePlayerTeamTextComponent(Object object) {
        super(object);
    }


    public static ScorePlayerTeamTextComponent P(String string) {
        if (ForgeVersion.MC_1_20_6.v()) {
            Zeck.notifyNativeStackTrace();
        }
        return new ScorePlayerTeamTextComponent(MStringTextComponent.s(ScorePlayerTeamTextComponent.zeckInstance.getMappings().Dh, string));
    }

    public String Y() {
        if (ForgeVersion.MC_1_16_5_ACTUAL.v()) {
            Zeck.notifyNativeStackTrace();
        }
        return ScorePlayerTeamTextComponent.zeckInstance.getMappings().Dh.W(this.getObject());
    }

    public static ScorePlayerTeamTextComponent B(String string) {
        return new ScorePlayerTeamTextComponent(ScorePlayerTeamTextComponent.zeckInstance.getMappings().Dh.i(string));
    }
}

