package gg.zeck.wrapper.impl;

import gg.zeck.mapping.mappings.MGameProfile;
import gg.zeck.wrapper.Wrapper;
import java.util.UUID;

public class GameProfile
extends Wrapper {
    public GameProfile(Object object) {
        super(object);
    }

    public static GameProfile create(UUID uUID, String string) {
        return new GameProfile(MGameProfile.N(GameProfile.zeckInstance.getMappingsMapperCompat().d, uUID, string));
    }

    public String getName() {
        return MGameProfile.P(GameProfile.zeckInstance.getMappingsMapperCompat().d, this.I);
    }

    public void setName(String string) {
        MGameProfile.z(GameProfile.zeckInstance.getMappingsMapperCompat().d).setObject(this.I, string);
    }

    public UUID getUUID() {
        return MGameProfile.h(GameProfile.zeckInstance.getMappingsMapperCompat().d, this.I);
    }
}

