package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class SessionType
extends Wrapper {
    public SessionType mojang() {
        return new SessionType(SessionType.zeckInstance.getMappingsMapperCompat().sessionType.getMojang());
    }

    public SessionType msa() {
        return new SessionType(SessionType.zeckInstance.getMappingsMapperCompat().sessionType.getMsa());
    }

    public SessionType legacy() {
        return new SessionType(SessionType.zeckInstance.getMappingsMapperCompat().sessionType.getLegacy());
    }

    public SessionType(Object wrappedObject) {
        super(wrappedObject);
    }
}
