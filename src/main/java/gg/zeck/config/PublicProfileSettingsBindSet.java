package gg.zeck.config;

import gg.zeck.config.PublicProfileSettings;
import gg.zeck.input.BindSet;

public class PublicProfileSettingsBindSet
extends BindSet {
    final PublicProfileSettings publicProfileSettings;

    @Override
    public void onBindActivated() {
    }

    public PublicProfileSettingsBindSet(PublicProfileSettings publicProfileSettings, int keyCode) {
        super(keyCode);
        this.publicProfileSettings = publicProfileSettings;
    }
}
