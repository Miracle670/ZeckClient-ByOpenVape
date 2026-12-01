package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MGameSettingsGuiScale;
import gg.zeck.wrapper.Wrapper;

public class GameSettingsGuiScale
extends Wrapper {
    public GameSettingsGuiScale(Object handle) {
        super(handle);
    }

    public Vec3 getBase() {
        return new Vec3(MGameSettingsGuiScale.getBase(GameSettingsGuiScale.zeckInstance.getMappingsMapperCompat().vecDeltaCodec, this.I));
    }
}
