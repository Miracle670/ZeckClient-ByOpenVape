package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class PlayerEventNameFormat
extends Wrapper {
    public String getUrl() {
        return PlayerEventNameFormat.zeckInstance.getMappingsMapperCompat().resourcePackSendPacket.getUrl(this.I);
    }

    public void setUrl(String url) {
        PlayerEventNameFormat.zeckInstance.getMappingsMapperCompat().resourcePackSendPacket.setUrl(this.I, url);
    }

    public PlayerEventNameFormat(Object handle) {
        super(handle);
    }

    public String getHash() {
        return PlayerEventNameFormat.zeckInstance.getMappingsMapperCompat().resourcePackSendPacket.getHash(this.I);
    }
}
