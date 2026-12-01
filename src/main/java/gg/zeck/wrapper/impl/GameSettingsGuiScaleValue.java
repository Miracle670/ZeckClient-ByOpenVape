package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class GameSettingsGuiScaleValue
extends Wrapper {
    public static int getAntialiasingLevel() {
        if (GameSettingsGuiScaleValue.zeckInstance.getMappingsMapperCompat().gameSettingsGuiScaleValue == null) {
            return 0;
        }
        return GameSettingsGuiScaleValue.zeckInstance.getMappingsMapperCompat().gameSettingsGuiScaleValue
                .getAntialiasingLevel();
    }


    public GameSettingsGuiScaleValue(Object valueHandle) {
        super(valueHandle);
    }
}

