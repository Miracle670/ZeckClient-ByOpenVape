package gg.zeck.ui.click.frame.impl.profile;

import gg.zeck.Zeck;
import gg.zeck.config.Profile;
import gg.zeck.ui.click.component.GuiClickListener;
import gg.zeck.ui.click.frame.impl.profile.ProfileListEntryComponent;

class ProfileListEntryOpenSettingsClickHandler
implements GuiClickListener {
    private final ProfileListEntryComponent entry;
    private final Profile profile;

    ProfileListEntryOpenSettingsClickHandler(ProfileListEntryComponent entry, Profile profile) {
        this.entry = entry;
        this.profile = profile;
    }

    @Override
    public void onPrimaryClick() {
        if (Zeck.INSTANCE.getProfilesManager().getActiveProfile().equals(this.profile)) {
            this.profile.captureCurrentState();
        }
        this.entry.openSettings();
    }

}

