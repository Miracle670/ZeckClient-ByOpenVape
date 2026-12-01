package gg.zeck.mapping.mappings;

import gg.zeck.mapping.MappedClasses;
import gg.zeck.mapping.Mapping;
import gg.zeck.mapping.MappingField;

public class MServerData
extends Mapping {
    private static final String SERVER_IP_FIELD_NAME = "serverIP";
    private final MappingField serverIpField;

    private String readServerIp(Object serverData) {
        return (String)this.serverIpField.getObject(serverData);
    }

    public static String getServerIp(MServerData mapping, Object serverData) {
        return mapping.readServerIp(serverData);
    }

    public MServerData() {
        super(MappedClasses.uR);
        this.serverIpField = this.J(SERVER_IP_FIELD_NAME, true, String.class);
    }
}

