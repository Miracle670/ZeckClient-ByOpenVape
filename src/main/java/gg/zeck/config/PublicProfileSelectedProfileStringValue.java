package gg.zeck.config;

import gg.zeck.Zeck;
import gg.zeck.config.Profile;
import gg.zeck.config.PublicProfileSettings;
import gg.zeck.utils.StringUtils;
import gg.zeck.value.StringValue;
import java.util.UUID;

public class PublicProfileSelectedProfileStringValue
extends StringValue {
    final PublicProfileSettings settings;
    private static final String MISSING_ONLINE_UUID_SUFFIX = " has no online uuid";


    @Override
    public String getValue() {
        Profile activeProfile = Zeck.INSTANCE.getProfilesManager().getActiveProfile();
        UUID onlineId = activeProfile.getOnlineId();
        if (onlineId == null) {
            // Built-in profiles have no online id; persist the stable local
            // id instead so the selection survives restarts.
            UUID localId = activeProfile.getLocalId();
            if (localId != null) {
                return localId.toString();
            }
            Zeck.debugLog(activeProfile.getName() + MISSING_ONLINE_UUID_SUFFIX);
            return "";
        }
        return onlineId.toString();
    }

    public PublicProfileSelectedProfileStringValue(PublicProfileSettings settings, Object owner, String name, String defaultValue) {
        super(owner, name, defaultValue);
        this.settings = settings;
    }

    @Override
    public void setValue(String profileIdentifier) {
        super.setValue(profileIdentifier);
        boolean isUuid = StringUtils.n(profileIdentifier);
        if (isUuid) {
            Profile profile = Zeck.INSTANCE.getProfilesManager().getProfileByLocalId(UUID.fromString(profileIdentifier));
            if (profile == null) {
                profile = Zeck.INSTANCE.getProfilesManager().getProfileByOnlineId(UUID.fromString(profileIdentifier));
            }
            if (profile != null) {
                PublicProfileSettings.setSelectedProfile(this.settings, profile);
            }
        } else {
            Profile profile = Zeck.INSTANCE.getProfilesManager().getProfileByName(profileIdentifier);
            if (profile != null) {
                PublicProfileSettings.setSelectedProfile(this.settings, profile);
            }
        }
    }
}
