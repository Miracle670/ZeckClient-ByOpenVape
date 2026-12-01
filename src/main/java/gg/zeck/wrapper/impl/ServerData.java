package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MServerData;
import gg.zeck.wrapper.Wrapper;

public class ServerData
extends Wrapper {
    public ServerData(Object wrappedObject) {
        super(wrappedObject);
    }

    public String getServerIp() {
        return MServerData.getServerIp(ServerData.zeckInstance.getMappingsMapperCompat().ht, this.I);
    }
}
