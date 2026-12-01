package gg.zeck.config;

import gg.zeck.config.GlobalSettingsPayload;
import gg.zeck.config.OnlineSettingsPayload;
import gg.zeck.config.SettingsPayload;
import gg.zeck.config.SettingsScope;

public enum SettingsDataType {
    GLOBAL(SettingsScope.GLOBAL, GlobalSettingsPayload.class),
    ONLINE(SettingsScope.ONLINE, OnlineSettingsPayload.class);

    private final SettingsScope scope;
    private final Class<? extends SettingsPayload> payloadClass;
    private static final /* synthetic */ SettingsDataType[] ENUM_VALUES;

    static {
        String[] serializedNames = new String[]{"ONLINE", "GLOBAL"};


        ENUM_VALUES = new SettingsDataType[]{GLOBAL, ONLINE};
    }

    public Class<? extends SettingsPayload> getPayloadClass() {
        return this.payloadClass;
    }

    private SettingsDataType(SettingsScope scope, Class<? extends SettingsPayload> payloadClass) {
        this.scope = scope;
        this.payloadClass = payloadClass;
    }

    public SettingsScope getScope() {
        return this.scope;
    }

}
