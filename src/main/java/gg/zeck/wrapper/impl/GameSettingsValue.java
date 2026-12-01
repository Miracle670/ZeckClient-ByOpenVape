package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MGameSettingsValue;
import gg.zeck.wrapper.Wrapper;

public class GameSettingsValue
extends Wrapper {
    public GameSettingsValue(Object object) {
        super(object);
    }

    public void a(Object object) {
        MGameSettingsValue.S(GameSettingsValue.zeckInstance.getMappingsMapperCompat().DM, this.I, object);
    }

    public void f(Object object) {
        GameSettingsValue.zeckInstance.getMappingsMapperCompat().DM.b(this.I, object);
    }

    public Object i() {
        return MGameSettingsValue.U(GameSettingsValue.zeckInstance.getMappingsMapperCompat().DM, this.I);
    }
}

