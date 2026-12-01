package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class ClientWorldInfo
extends Wrapper {
    public void setDayTime(long dayTime) {
        ClientWorldInfo.zeckInstance.getMappingsMapperCompat().clientWorldInfo.setDayTime(this.I, dayTime);
    }

    public ClientWorldInfo(Object wrappedObject) {
        super(wrappedObject);
    }

    public void setGameTime(long gameTime) {
        ClientWorldInfo.zeckInstance.getMappingsMapperCompat().clientWorldInfo.setGameTime(this.I, gameTime);
    }
}
