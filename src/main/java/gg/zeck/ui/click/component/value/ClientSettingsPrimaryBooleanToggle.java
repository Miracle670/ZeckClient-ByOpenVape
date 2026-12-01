package gg.zeck.ui.click.component.value;

import gg.zeck.config.PublicProfileSettings;
import gg.zeck.ui.click.component.value.BooleanToggleComponent;
import gg.zeck.value.BooleanValue;
import java.awt.Color;

public final class ClientSettingsPrimaryBooleanToggle
extends BooleanToggleComponent {
    final PublicProfileSettings publicProfileSettings;

    public ClientSettingsPrimaryBooleanToggle(BooleanValue booleanValue, PublicProfileSettings publicProfileSettings) {
        super(booleanValue);
        this.publicProfileSettings = publicProfileSettings;
    }

    @Override
    public Color getDisabledOverlayColor() {
        return ClientSettingsPrimaryBooleanToggle.J.r;
    }

    @Override
    public boolean V$src$Z$1xhop3l() {
        return this.publicProfileSettings.notifications.getEffectiveValue();
    }
}
